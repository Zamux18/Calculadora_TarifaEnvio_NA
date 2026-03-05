public class CalculadoraTarifaEnvio {

    /* Calcula la tarifa final de envío según el número de paquetes del pedido. */

    public double calcularTarifa(int n, int c) {

        if (n < 0 || c < 0) {
            throw new IllegalArgumentException("El número de paquetes y el coste base deben ser positivos.");


            double Descuento

            if (n > 20) {
                Descuento = 0.25; // 25% de descuento en el envío
            } else if (n > 10) {
                Descuento = 0.15; // 15% de descuento
            } else if (n > 5) {
                Descuento = 0.05; // 5% de descuento
            } else {
                Descuento = 0; // Sin descuento
            }

            return c - (c * Descuento);
        }


        return 0;
    }
}