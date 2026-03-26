// 1. Interface Command
interface Command {
    void execute();
    void undo(); // Opcional: para suportar desfazer
}

// 2. Receiver (A classe que faz o trabalho real)
class Light {
    public void on() { System.out.println("A luz está ACESA."); }
    public void off() { System.out.println("A luz está APAGADA."); }
}

// 3. ConcreteCommands
class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

// 4. Invoker (O controle remoto)
class RemoteControl {
    private Command slot;
    
    public void setCommand(Command command) { this.slot = command; }
    
    public void pressButton() { slot.execute(); }
}

// 5. Client (Uso do padrão)
public class Main {
    public static void main(String[] args) {
        Light livingRoomLight = new Light();
        Command lightOn = new LightOnCommand(livingRoomLight);
        
        RemoteControl remote = new RemoteControl();
        remote.setCommand(lightOn);
        remote.pressButton(); // Output: A luz está ACESA.
    }
}