public class DerivativeTask {
    public static void main(String[] args) {
        double x = Math.PI / 2; // 測試點：x = π/2 (90度)
        double h = 0.0001;      // 微小的增量

        // 1. 使用公式計算 sin(x) 的數值導數
        double numericalDerivative = (Math.sin(x + h) - Math.sin(x - h)) / (2 * h);

        // 2. 理論上的導數：sin(x) 的導數是 cos(x)
        double analyticalDerivative = Math.cos(x);

        System.out.println("在 x = π/2 時：");
        System.out.println("數值估算斜率: " + numericalDerivative);
        System.out.println("理論實際斜率: " + analyticalDerivative);
        System.out.println("誤差值: " + Math.abs(numericalDerivative - analyticalDerivative));
    }
}