# Lab02: AirPurifier

## 1. Class description

Instance variables: model, serialNo, make, price, color, dimension, isOn, fanSpeed, mode, pm25Density

Instance methods: turnOn(), turnOff(), setFanSpeed(int), setMode(Mode), setPm25Density(int), status()

Class variables: totalCount

Class methods: getTotalCount()

## 2. Implement

- turnOn(): ไม่รับ input ไม่ return ตั้ง isOn เป็น true (ถ้า fanSpeed เป็น 0 จะเปลี่ยนเป็น 1)
- turnOff(): ไม่รับ input ไม่ return ตั้ง isOn เป็น false และ fanSpeed เป็น 0
- setFanSpeed(int speed): รับความแรงลมเป็น input ไม่ return ถ้าเครื่องปิดอยู่หรือค่าไม่อยู่ในช่วง 0-3 จะไม่เปลี่ยนค่า นอกนั้นตั้งค่า fanSpeed
- setMode(Mode mode): รับโหมดเป็น input ไม่ return เก็บค่าลงใน mode
- setPm25Density(int value): รับค่าฝุ่น PM2.5 เป็น input ไม่ return เก็บค่าลง pm25Density และถ้าเครื่องเปิดอยู่ในโหมด AUTO จะปรับความแรงลมเป็น 3 เมื่อ value > 100, เป็น 2 เมื่อ value > 35, นอกนั้นเป็น 1
- status(): ไม่รับ input return String สรุป model, serialNo, สถานะเปิด/ปิด, ความแรงลม, โหมด return ค่า PM2.5
- getTotalCount(): ไม่รับ input return ค่า totalCount (int)
- Constructor: รับ model และ serialNo เป็น input (และอาจรับ make, price, color, dimension เพิ่มได้) ตั้งค่า field เริ่มต้นให้เครื่องปิด ความแรงลมเป็น 0 โหมด AUTO และบวก totalCount เพิ่ม 1