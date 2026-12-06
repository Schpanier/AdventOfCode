from collections import Counter

input = """
roygbvroygbvroygbv
"""

with open(r"2026\Day2\input.txt") as f:
    data = f.read()

pattern = "roygbv"

POS_PATTERN = {'r':0, 'o':1, 'y':2,'g':3,'b':4,'v':5}
PATTERN_POS = {0: 'r', 1:'o', 2:'y',3:'g',4:'b',5:'v'}


def get_distance(pos, obj):
    
    pos_pattern_pos = POS_PATTERN[pos]
    pos_pattern_obj = POS_PATTERN[obj]
    if (pos_pattern_pos < pos_pattern_obj):
        res = pos_pattern_obj - pos_pattern_pos
    
    if (pos_pattern_pos > pos_pattern_obj):
        res = 6 - pos_pattern_pos + pos_pattern_obj
    
    if (pos == obj):
        res = 6
        
    return res

def parse_lines_part_1(input):
    program = ''.join(list(input.strip().split('/n')))
    tot = 0
    pos = 'r'
    for obj in program:
        dist = get_distance(pos, obj)
        pos = obj
        tot += dist
        
    return tot

print(parse_lines_part_1(data))

def parse_lines_part_2(input):
    program = ''.join(list(input.strip().split('/n')))
    dico = Counter(program)
    print(dico)
        
    ordre = 'rvbgyo'
        
    new_pattern = "".join(lettre * dico[lettre] for lettre in ordre)
    
    return parse_lines_part_1(new_pattern)
        
print(parse_lines_part_2(data))
