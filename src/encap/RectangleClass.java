package encap;

class Rectangle {
    int length;
    int breadth;

    // No-parameter constructor (default 1x1)
    Rectangle() {
        length = 1;
        breadth = 1;
    }

    // One-parameter constructor (square)
    Rectangle(int side) {
        length = side;
        breadth = side;
    }

    // Two-parameter constructor (rectangle)
    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }


	}


