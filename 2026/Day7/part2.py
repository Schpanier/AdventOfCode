import numpy as np

with open("2026/Day7/input.txt", encoding="utf-8") as f:
    lines = [l.strip() for l in f if l.strip()]

ats, froms, betweens = [], [], []
for line in lines:
    tokens = line.split(" ")
    if "between" in tokens:
        betweens.append((tokens[0], tokens[-3], tokens[-1]))
    elif "from" in tokens:
        dx, dy = (int(v) for v in tokens[2].split(","))
        froms.append((tokens[0], tokens[-1], dx, dy))
    else:
        x, y = (int(v) for v in tokens[-1].split(","))
        ats.append((tokens[0], x, y))

# Union-Find pondéré : pour chaque noeud, offset[n] = position(root[n]) - position(n).
parent = {}
offset = {}


def find(n):
    parent.setdefault(n, n)
    offset.setdefault(n, (0, 0))
    if parent[n] == n:
        return n, (0, 0)
    r, o = find(parent[n])
    new_off = (offset[n][0] + o[0], offset[n][1] + o[1])
    parent[n] = r
    offset[n] = new_off
    return r, new_off


def union(a, b, diff):
    # b = a + diff
    ra, oa = find(a)
    rb, ob = find(b)
    if ra == rb:
        return
    off = (oa[0] - ob[0] - diff[0], oa[1] - ob[1] - diff[1])
    parent[rb] = ra
    offset[rb] = off


for subj, ref, dx, dy in froms:
    union(ref, subj, (dx, dy))

# positions connues directement (ancrages), exprimées pour la racine du groupe de chaque ancrage.
anchor_value = {}  # root -> (x, y) absolu
for name, x, y in ats:
    r, o = find(name)
    anchor_value[r] = (x + o[0], y + o[1])

# toutes les racines distinctes utilisées par une contrainte "between"
roots_used = set()
for mid, first, last in betweens:
    roots_used.add(find(mid)[0])
    roots_used.add(find(first)[0])
    roots_used.add(find(last)[0])

free_roots = sorted(r for r in roots_used if r not in anchor_value)
index = {r: i for i, r in enumerate(free_roots)}
n = len(free_roots)

A = np.zeros((len(betweens), n))
bx = np.zeros(len(betweens))
by = np.zeros(len(betweens))

for row, (mid, first, last) in enumerate(betweens):
    rm, om = find(mid)
    rf, of = find(first)
    rl, ol = find(last)

    # 2*mid - first - last = 0  =>  2*root_mid - root_first - root_last = 2*om - of - ol
    const_x = 2 * om[0] - of[0] - ol[0]
    const_y = 2 * om[1] - of[1] - ol[1]

    for root, coeff in ((rm, 2), (rf, -1), (rl, -1)):
        if root in anchor_value:
            ax, ay = anchor_value[root]
            const_x -= coeff * ax
            const_y -= coeff * ay
        else:
            A[row, index[root]] += coeff

    bx[row] = const_x
    by[row] = const_y

sol_x, *_ = np.linalg.lstsq(A, bx, rcond=None)
sol_y, *_ = np.linalg.lstsq(A, by, rcond=None)

root_x_coord = find("X")[0]
offset_x = find("X")[1]

if root_x_coord in anchor_value:
    ax, ay = anchor_value[root_x_coord]
else:
    i = index[root_x_coord]
    ax, ay = sol_x[i], sol_y[i]

x = round(ax - offset_x[0])
y = round(ay - offset_x[1])
print(f"X = {x},{y}")
