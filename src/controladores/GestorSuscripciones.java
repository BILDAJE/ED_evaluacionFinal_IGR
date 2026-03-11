package controladores;

public class GestorSuscripciones {

    /**
     * Calcula el costo total de una suscripción.
     * REGLAS:
     * 1. Plan "basico": 10 euros al mes. Plan "premium": 15 euros al mes.
     * 2. Descuento anual: Si se contratan 12 o más meses, se aplica un 10% de descuento al total.
     * 3. Código promocional: Si tienePromo es true, se restan 20 euros al total final.
     * 4. El costo final a cobrar NUNCA puede ser negativo (el mínimo es 0.0).
     * @param plan tipo de plan contratado por el usuario ("bascio","premiun")
     * @param meses cantidad de meses que dura la suscripción
     * @param tienePromo  indica si el siguiente usuario dispone de un codigo promocional
     * @return costo final de la suscripción tras aplicar descuentos y promociones
     */
    public double calcularCosto(String plan, int meses, boolean tienePromo) {
        double costoMes = 10.0;

        // BUG: comparación de String incorrecta
        // if (plan == "premium") {

        if ("premium".equals(plan)) {
            costoMes = 15.0;
        }

        double total = costoMes * meses;

        if (meses >= 12) {
            total = total - (total * 0.10);
        }

        if (tienePromo) {
            total -= 20.0;
        }

        // BUG: el costo final nunca puede ser negativo
        // return total;

        if (total < 0) {
            total = 0.0;
        }

        return total;
    }

    /**
     * Determina si un usuario tiene acceso a un estreno exclusivo.
     * REGLAS:
     * 1. Los usuarios con plan "premium" siempre pueden ver los estrenos.
     * 2. Los usuarios con plan "basico" solo pueden verlo si llevan 30 o más días suscritos.
     * @param plan tipo de plan del usuario ("basico" o"premiun")
     * @param diasSuscrito número de dias que el usuario lleva suscrito 
     * @return true si el usuario puede acceder al estreno, false en caso contrario
     * @author dmjProfesor
     */
    public boolean puedeVerEstreno(String plan, int diasSuscrito) {

        // BUG: comparación incorrecta de Strings
        // if (plan=="premium") {

        if ("premium".equals(plan)) {
            return true;
        }

        // BUG: comparación incorrecta de Strings y límite incorrecto
        // if (plan=="basico" && diasSuscrito > 30) {

        if ("basico".equals(plan) && diasSuscrito >= 30) {
            return true;
        }

        return false;
    }

    /**
     * Gestiona la solicitud de cambio de plan del usuario.
     * REGLAS:
     * 1. Si el usuario tiene deudas (saldoPendiente > 0), NO puede hacer ningún cambio (retorna false).
     * 2. Se permite mejorar el plan (Upgrade): de "basico" a "premium" (retorna true).
     * 3. NO se permite rebajar el plan (Downgrade): de "premium" a "basico" (retorna false).
     * 4. Si el plan actual y el nuevo son el mismo, no hay cambio (retorna false).
     * @param planActual plan actual del usuario
     * @param nuevoPlan plan al que el usuario desea cambiar
     * @param saldoPendiente cantidad de dinero que el usuario debe a la plataforma
     * @return True si el cambio de plan es valido, false si no se permite el cambio
     * @author dmjProfesor
     */
    public boolean cambiarPlan(String planActual, String nuevoPlan, double saldoPendiente) {

        // BUG: primero debe comprobar si hay deuda
        // if (planActual=="basico" && nuevoPlan=="premium") {

        if (saldoPendiente > 0) {
            return false;
        }

        // BUG: comparación incorrecta de Strings
        // if (planActual=="basico" && nuevoPlan=="premium") {

        if ("basico".equals(planActual) && "premium".equals(nuevoPlan)) {
            return true;
        }

        // BUG: permitía downgrade cuando no está permitido
        // if (planActual=="premium" && nuevoPlan=="basico") {
        //     return true;
        // }

        if ("premium".equals(planActual) && "basico".equals(nuevoPlan)) {
            return false;
        }

        // BUG: faltaba comprobar si el plan es el mismo
        if (planActual.equals(nuevoPlan)) {
            return false;
        }

        return false;
    }
}
