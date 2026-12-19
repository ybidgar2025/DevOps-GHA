def sum(a,b,c):
    return a + b + c
def test_sum():
    assert sum(1, 2, 3) == 6
    assert sum(-1, 1, 0) == 0
    assert sum(0, 0, 0) == 0
    assert sum(10, 20, 30) == 60