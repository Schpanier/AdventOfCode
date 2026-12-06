from collections import Counter

input = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
"""

with open(r"2026\Day1\input.txt") as f:
    data = f.read()

def parse_lines_part_1(input):
    lines = [int(line) for line in input.strip().split('\n')]
    dico = Counter({})
    for line in lines:
        dico[line] = dico.get(line, 0) + 1
        print(dico)
    top_3 = dico.most_common(3)
    
    return top_3[0][0] * top_3[1][0] * top_3[2][0]

print(parse_lines_part_1(data))

def parse_lines_part_2(input):
    lines = [int(line) for line in input.strip().split('\n')]
    dico = Counter({})
    for line in lines:
        dico[line] = dico.get(line, 0) + 1
    least_3 = dico.most_common()[-3:]
    
    return least_3[0][0] * least_3[1][0] * least_3[2][0]

print(parse_lines_part_2(data))
