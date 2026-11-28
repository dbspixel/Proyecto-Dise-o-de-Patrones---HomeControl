package homecontrol.principal;

import homecontrol.abstracciones.Dispositivo;
import homecontrol.adapters.CerraduraAdapter;
import homecontrol.automatizacion.Escena;
import homecontrol.automatizacion.HubCentral;
import homecontrol.bridge.ControlRemotoAvanzado;
import homecontrol.bridge.ControlRemotoBasico;
import homecontrol.command.ComandoAjustarTemperatura;
import homecontrol.command.ComandoApagarLuz;
import homecontrol.command.ComandoBloquearCerradura;
import homecontrol.command.ComandoDesbloquearCerradura;
import homecontrol.command.ControlComandos;
import homecontrol.composite.GrupoDispositivos;
import homecontrol.decorator.DecoradorBitacora;
import homecontrol.decorator.DecoradorConsumo;
import homecontrol.dispositivos.LuzIntenligente;
import homecontrol.dispositivos.Termostato;
import homecontrol.fabrica.DispositivoFactory;
import homecontrol.fabrica.DispositivoFactoryAbstract;
import homecontrol.fabrica.FabricaDispositivosInteligentes;
import homecontrol.fabrica.FabricaDispositivosLegacy;
import homecontrol.facade.HomeControlFacade;
import homecontrol.memento.HistorialTermostato;
import homecontrol.observer.LuzAutomatica;
import homecontrol.observer.NotificadorMovil;
import homecontrol.observer.SensorMovimiento;
import homecontrol.observer.SensorTemperatura;
import homecontrol.proxy.CerraduraProxy;

public class Main {
    public static void main(String[] args) {
        // 1. Usando Singleton (HubCentral) + Factory interna del Hub (GRASP Creador/Experto)
        System.out.println("\n -- REGISTRANDO DISPOSITIVOS EN EL HUB (FACTORY) --");
        System.out.println("Configurando Hub central..");
        HubCentral hub = HubCentral.getInstancia();
        Dispositivo luz1 = hub.registrarDispositivo("LUZ", "Luz Sala", "Sala");
        Dispositivo cerradura1 = hub.registrarDispositivo("CERRADURA_SEGURA", "Cerradura Puerta", "Entrada");
        Dispositivo termostato1 = hub.registrarDispositivo("TERMOSTATO", "Termostato Principal", "Pasillo");

        // 3. Usando Builder (Patrón Creacional Adicional)
        System.out.println("\n -- CREANDO ESCENA CON BUILDER --");
        Escena modoNoche = new Escena.Builder("Modo Noche Personalizado")
                .conIntensidadLuces(10)
                .conTemperatura(18.0)
                .construir();
        System.out.println("Configuracion guardada: " + modoNoche.toString());

        // 4. Usando Prototype (clonado de escenas)
        System.out.println("\n --PROBANDO PROTOTYPE-- ");
        Escena copia = modoNoche.clonar();          // copia exacta del prototipo
        copia.setNombre("Modo Noche Invitados");    // modificamos SOLO la copia
        copia.setIntensidadLuces(30);
        copia.setTemperaturaObjetivo(20.5);
        System.out.println("Original : " + modoNoche);
        System.out.println("Copia    : " + copia);
        System.out.println("Son objetos independientes? " + (modoNoche != copia));

        // 5. Usando Observer
        System.out.println("\n --PROBANDO OBSERVER-- ");
        SensorMovimiento sensor = new SensorMovimiento();
        LuzAutomatica luzAuto = new LuzAutomatica("Luz Pasillo");
        NotificadorMovil push = new NotificadorMovil("Damerson");
        sensor.agregarObservador(luzAuto);
        sensor.agregarObservador(push);
        sensor.detectar();
        System.out.println("-- Quitando al notificador --");
        sensor.quitarObservador(push);
        sensor.detectar();
        SensorTemperatura sensorTemp = new SensorTemperatura();
        sensorTemp.agregarObservador(push);
        sensorTemp.registrarTemperatura(25.0);
        sensorTemp.registrarTemperatura(33.5);

        // 6. Usando State (la luz es el contexto)
        System.out.println("\n --PROBANDO STATE-- ");
        LuzIntenligente luzEstado = new LuzIntenligente("Luz Estudio", "Estudio");
        System.out.println("Estado inicial: " + luzEstado.getEstado());
        luzEstado.alternar();
        System.out.println("Estado actual: " + luzEstado.getEstado());
        luzEstado.alternar();
        System.out.println("Estado actual: " + luzEstado.getEstado());

        // 7. Usando Adapter
        System.out.println("\n --PROBANDO ADAPTER-- ");
        CerraduraAdapter cerraduraVieja = new CerraduraAdapter();
        cerraduraVieja.bloquear();
        cerraduraVieja.desbloquear();
        Dispositivo termoViejo = DispositivoFactory.crearDispositivo("TERMOSTATO_LEGACY", "", "");
        termoViejo.ejecutarAccion();

        // 8. Usando Decorator
        System.out.println("\n --PROBANDO DECORATOR-- ");
        hub.registrarDispositivo("LUZ", "Luz Jardin", "Jardin");
        DecoradorBitacora.sobre("Luz Jardin");
        Dispositivo luzJardin = DecoradorConsumo.sobre("Luz Jardin");
        luzJardin.ejecutarAccion();
        luzJardin.ejecutarAccion();
        System.out.println("[CONSUMO] Total acumulado en " + luzJardin.getNombre() + ": 1.0 Wh");

        // 9. Usando Composite
        System.out.println("\n --PROBANDO COMPOSITE-- ");
        GrupoDispositivos dormitorio = new GrupoDispositivos("Dormitorio", "Piso 2");
        dormitorio.agregar(DispositivoFactory.crearDispositivo("LUZ", "Luz Dormitorio", "Dormitorio"));
        dormitorio.agregar(DispositivoFactory.crearDispositivo("TERMOSTATO", "Termostato Dormitorio", "Dormitorio"));
        GrupoDispositivos casa = new GrupoDispositivos("Casa", "Lima");
        casa.agregar(luz1);
        casa.agregar(cerradura1);
        casa.agregar(dormitorio);
        casa.mostrar("");
        casa.ejecutarAccion();

        // 10. Usando Proxy
        System.out.println("\n --PROBANDO PROXY-- ");
        CerraduraProxy segura = (CerraduraProxy) DispositivoFactory.crearDispositivo("CERRADURA_SEGURA", "Cerradura Garaje", "Garaje");
        System.out.println("(El proxy aun no creo la cerradura real)");
        segura.desbloquear();
        segura.autenticar("0000");
        segura.desbloquear();
        segura.autenticar("1234");
        segura.desbloquear();
        segura.cerrarSesion();

        // 11. Usando Bridge
        System.out.println("\n --PROBANDO BRIDGE-- ");
        ControlRemotoBasico basico = new ControlRemotoBasico("WIFI");
        basico.encender("Luz Sala");
        basico.cambiarProtocolo("ZIGBEE");
        basico.apagar("Luz Sala");
        ControlRemotoAvanzado avanzado = new ControlRemotoAvanzado("ZIGBEE");
        avanzado.programarEncendido("Luz Jardin", "19:30");
        avanzado.cambiarProtocolo("WIFI");
        avanzado.modoEco("Termostato Principal");

        // 12. Usando Command
        System.out.println("\n --PROBANDO COMMAND-- ");
        ControlComandos control = new ControlComandos();
        control.ejecutar(new ComandoApagarLuz("Luz Sala"));
        control.ejecutar(new ComandoBloquearCerradura("Cerradura Puerta"));
        control.ejecutar(new ComandoDesbloquearCerradura("Cerradura Puerta"));
        control.ejecutar(new ComandoAjustarTemperatura("Termostato Principal", 20.0));
        System.out.println("-- Deshaciendo 2 comandos --");
        control.deshacer(2);

        // 13. Usando Memento
        System.out.println("\n --PROBANDO MEMENTO-- ");
        Termostato termo = (Termostato) termostato1;
        HistorialTermostato historial = new HistorialTermostato();
        termo.setTemperatura(24.0);
        historial.guardar(termo.crearMemento());
        termo.setTemperatura(20.0);
        historial.guardar(termo.crearMemento());
        termo.setTemperatura(16.0);
        System.out.println("Temperatura actual: " + termo.medir() + "°C");
        termo.restaurar(historial.deshacer());
        System.out.println("Tras restaurar: " + termo.medir() + "°C");
        termo.restaurar(historial.deshacer());
        System.out.println("Tras restaurar: " + termo.medir() + "°C");

        // 15. Abstract Factory (el cliente trabaja solo con la interfaz de familia)
        System.out.println("\n --PROBANDO ABSTRACT FACTORY-- ");
        crearYMostrarDispositivos(new FabricaDispositivosInteligentes(), "FAMILIA INTELIGENTE");
        crearYMostrarDispositivos(new FabricaDispositivosLegacy(), "FAMILIA LEGACY");

        // 16. Facade completo (HomeControlFacade)
        System.out.println("\n --PROBANDO FACADE COMPLETO-- ");
        HomeControlFacade facade = new HomeControlFacade();
        facade.ejecutarTodosLosDispositivos();
        facade.modoNoche();
        facade.revertirEscena();
        facade.modoDia();
        facade.mostrarEstado();
    }

    /**
     * Cliente del patron Abstract Factory: recibe la fabrica por su interfaz y
     * crea+toda la familia SIN conocer ninguna clase concreta de dispositivo.
     */
    private static void crearYMostrarDispositivos(DispositivoFactoryAbstract fabrica, String nombreFamilia) {
        System.out.println("[" + nombreFamilia + "]");
        Dispositivo luz = fabrica.crearLuz("Luz pasillo", "Piso 1");
        Dispositivo cerradura = fabrica.crearCerradura("Cerradura garage", "Exterior");
        Dispositivo termostato = fabrica.crearTermostato("Clima bodega", "Sotano");

        for (Dispositivo d : new Dispositivo[]{luz, cerradura, termostato}) {
            System.out.println("  Creado: " + d.getNombre() + " -> " + d.getClass().getSimpleName());
            d.ejecutarAccion();
        }
    }
}
