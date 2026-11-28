public class Main {

    public static void main(String[] args) {
        Turtle cm = new Turtle();

        // 1.เกล็ดหิมะ

        int armCount = 6;                        // เกล็ดหิมะ 6 แขน
        double armTurnAngle = 360.0 / armCount;  // มุมหมุนไปแขนถัดไป
        double branchAngle = 45;                 // มุมที่กิ่งแยกออกจากแขน
        double branchStartRatio = 0.6;           // จุดแยกกิ่งอยู่ที่ 60% ของแขน
        double branchLengthRatio = 0.4;          // กิ่งยาว 40% ของแขน
        double snowflakeLineWidth = 3;           // ความหนาเส้นของเกล็ดหิมะ (เท่ากันทุกอัน)
        String snowflakeColor = "deepskyblue";   // สีของเกล็ดหิมะ (สีเดียวกันทุกอัน)

        // แต่ละแถวคือ {ตำแหน่ง x, ตำแหน่ง y, ขนาดเกล็ด}
        double[][] snowflakes = {
                {-200, 200, 22}, {200, 205, 18}, {-205, 80, 16},
                {205, 95, 24}, {-200, -60, 20}, {205, -70, 16},
                {-160, -200, 18}, {170, -205, 22}, {-60, 215, 12}
        };

        // ตั้งสีและความหนาครั้งเดียวสำหรับเกล็ดหิมะทั้งหมด
        cm.penColor(snowflakeColor);
        cm.width(snowflakeLineWidth);

        for (int flakeIndex = 0; flakeIndex < snowflakes.length; flakeIndex++) {
            double flakeSize = snowflakes[flakeIndex][2];
            double branchLength = branchLengthRatio * flakeSize;

            cm.up();        // ยกปากกาก่อนย้ายตำแหน่ง
            cm.setPosition(snowflakes[flakeIndex][0], snowflakes[flakeIndex][1], 0);
            cm.down();      // วางปากกา

            for (int arm = 0; arm < armCount; arm++) {
                cm.forward(branchStartRatio * flakeSize);       // เดินไปถึงจุดแยกกิ่ง
                cm.left(branchAngle);       // เลี้ยวซ้าย 45° หันไปทางกิ่งซ้าย
                cm.forward(branchLength);       // วาดกิ่งซ้าย
                cm.backward(branchLength);      // ถอยกลับมาที่จุดแยก
                cm.right(2 * branchAngle);      // เลี้ยวขวา 90° หันไปทางกิ่งขวา
                cm.forward(branchLength);       // กิ่งขวา
                cm.backward(branchLength);
                cm.left(branchAngle);
                cm.forward(branchLength);
                cm.backward(flakeSize);     // ถอยกลับมาที่ศูนย์กลาง
                cm.right(armTurnAngle);     // หมุนไปแขนถัดไป
            }
            cm.up();
        }

        // 2.กวาง

        double[][] reindeerParts = {
                {72, 91, 102, 148, 11, 1},     //  0 เขา: ก้านหลัก
                {102, 148, 110, 170, 10, 1},   //  1 เขา: กิ่งบน
                {88, 121, 126, 127, 10, 1},    //  2 เขา: กิ่งข้าง
                {121, 69, 96, 58, 36, 1},      //  3 หู (ด้านนอก)
                {118, 66, 100, 59, 18, 1},     //  4 หู (ด้านใน)
                {68, -92, 76, -80, 24, 0},     //  5 หาง
                {-8, -104, 8, -104, 105, 0},   //  6 ลำตัว
                {0, -92, 1, -118, 44, 0},      //  7 ท้อง
                {36, -148, 50, -148, 24, 1},   //  8 กีบเท้า
                {-3, -125, -2, -150, 4, 0},    //  9 เส้นแบ่งขา
                {-33, 11, 33, 11, 137, 0},     // 10 หน้า
                {70, -20, 71, -20, 26, 1},     // 11 แก้ม
                {-9, -25, 9, -25, 52, 0},      // 12 ส่วนปากสีอ่อน (snout)
                {0, -8, 1, -8, 26, 0},         // 13 จมูก
                {0, -31, 10, -26, 3, 1},       // 14 ปากยิ้ม
                {49, 5, 50, 5, 30, 1},         // 15 ตา
                {45, 13, 46, 13, 9, 1},        // 16 ประกายตา
                {-5, 118, 25, 152, 72, 0},     // 17 หมวก
                {-46, 99, 46, 99, 33, 0}       // 18 ขอบหมวก
        };

        // สีเส้นของแต่ละส่วน เรียงตามลำดับเดียวกับด้านบน
        String[] partColors = {
                "sienna", "sienna", "sienna",            // 0-2 เขา
                "peru", "hotpink",                       // 3-4 หู
                "peru", "peru", "orange",                // 5-7 หาง ลำตัว ท้อง
                "saddlebrown", "saddlebrown",            // 8-9 กีบ เส้นแบ่งขา
                "peru", "hotpink", "orange",             // 10-12 หน้า แก้ม ส่วนปาก
                "red", "saddlebrown",                    // 13-14 จมูก ปาก
                "black", "skyblue",                      // 15-16 ตา ประกายตา
                "red", "deepskyblue"                     // 17-18 หมวก ขอบหมวก
        };

        double lineWidth = 4;            // ความหนาของเส้นขอบ
        double thinLineWidth = 4;        // ชิ้นที่กว้างไม่เกินค่านี้ให้วาดเป็นเส้นตรง
        int arcSteps = 18;               // ปลายมนแต่ละด้านแบ่งเป็น 18 ช่วง
        double arcStepAngle = 180.0 / arcSteps;

        for (int partIndex = 0; partIndex < reindeerParts.length; partIndex++) {
            double[] part = reindeerParts[partIndex];
            double partWidth = part[4];
            double radius = partWidth / 2;
            int copyCount = (part[5] == 1) ? 2 : 1;   // ชิ้นสมมาตรวาด 2 ครั้ง

            for (int copy = 0; copy < copyCount; copy++) {
                double side = (copy == 0) ? 1 : -1;  // -1 = กลับค่า x เป็นฝั่งตรงข้าม
                double startX = side * part[0];
                double startY = part[1];
                double endX = side * part[2];
                double endY = part[3];

                if (partWidth <= thinLineWidth) {
                    // ชิ้นบาง: วาดเป็นเส้นตรงเส้นเดียว
                    cm.penColor(partColors[partIndex]);
                    cm.width(lineWidth);
                    cm.up();
                    cm.setPosition(startX, startY);
                    cm.down();
                    cm.setPosition(endX, endY);
                } else {
                    // ขั้นที่ 1: ลากเส้นสีขาวหนาเท่าชิ้นส่วน เพื่อบังเส้นของชิ้นที่อยู่ด้านหลัง
                    cm.penColor("white");
                    cm.width(partWidth);
                    cm.up();
                    cm.setPosition(startX, startY);
                    cm.down();
                    cm.setPosition(endX, endY);

                    // ขั้นที่ 2: วาดเส้นขอบแคปซูลโดยเดินรอบชิ้นส่วน
                    double length = Math.hypot(endX - startX, endY - startY);
                    double heading = Math.toDegrees(Math.atan2(endY - startY, endX - startX));
                    double headingRadians = Math.toRadians(heading);
                    double chordLength = 2 * radius * Math.sin(Math.toRadians(arcStepAngle / 2));

                    cm.penColor(partColors[partIndex]);
                    cm.width(lineWidth);
                    cm.up();
                    // เริ่มที่ขอบด้านขวาของจุดเริ่ม แล้วหันไปทางจุดจบ
                    cm.setPosition(startX + radius * Math.sin(headingRadians),
                            startY - radius * Math.cos(headingRadians), heading);
                    cm.down();

                    for (int endIndex = 0; endIndex < 2; endIndex++) {
                        cm.forward(length);                      // เดินตามด้านยาว
                        for (int arcStep = 0; arcStep < arcSteps; arcStep++) {
                            cm.left(arcStepAngle / 2);           // เดินโค้งครึ่งวงกลมที่ปลาย
                            cm.forward(chordLength);
                            cm.left(arcStepAngle / 2);
                        }
                    }
                }
            }
            cm.up();
        }
    }
}