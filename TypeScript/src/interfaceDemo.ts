class Point {
  x: number;
  y: number;
  constructor(x: number, y: number);  // Option 1: Two numbers
  constructor(coordinates: string);   // Option 2: Single "x,y" string
  constructor();
  constructor(tt : boolean);                      // Option 3: Default zero arguments
  constructor(param1?: number | string | boolean, param2?: number) {
    if (typeof param1 === "number" && typeof param2 === "number") {
      // Handles: constructor(x: number, y: number)
      this.x = param1;
      this.y = param2;
    } else if (typeof param1 === "string") {
      // Handles: constructor(coordinates: string)
      const parts = param1.split(",");
      // this.x = parseFloat(parts[0]);
      // this.y = parseFloat(parts[1]);
    } else {
      this.x = 0;
      this.y = 0;
    }
  }
}



const p1 = new Point(10, 20);       // ✅ Valid (Two numbers) -> Point { x: 10, y: 20 }
const p2 = new Point("15,30");      // ✅ Valid (String)      -> Point { x: 15, y: 30 }
const p3 = new Point();             // ✅ Valid (No args)    -> Point { x: 0, y: 0 }
