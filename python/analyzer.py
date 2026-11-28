import sys
import statistics

def main():
    marks = [float(x) for x in sys.argv[1:]]
    if not marks:
        print("No marks received")
        return
    print(f"Count   : {len(marks)}")
    print(f"Average : {statistics.mean(marks):.2f}")
    print(f"Median  : {statistics.median(marks):.2f}")
    print(f"Highest : {max(marks)}")
    print(f"Lowest  : {min(marks)}")
    if len(marks) > 1:
        print(f"Std Dev : {statistics.stdev(marks):.2f}")

if __name__ == "__main__":
    main()
