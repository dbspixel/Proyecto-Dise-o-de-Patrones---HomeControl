/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homecontrol.automatizacion;

/**
 * Contrato del patrón Prototype: todo objeto clonable debe poder
 * devolver una copia independiente de sí mismo.
 *
 * @author Administrator
 */
public interface Prototipo {

    /**
     * Devuelve una copia exacta (independiente) del prototipo.
     *
     * @return nuevo objeto con los mismos datos
     */
    Escena clonar();
}
