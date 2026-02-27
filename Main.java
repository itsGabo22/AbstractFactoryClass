//__autor__ = "Gabriel Esteban Paz Guerrero"
//__license__ = "GPL"
//__version__ = "1.0.0"
//__email__ = "gabriel.pazg@campusucc.edu.com"

// Interfaces de los productos
interface Weapon {
  String getName();
}

interface Armor {
  String getMaterial();
}

// Productos concretos para Guerrero
class Sword implements Weapon {
  public String getName() {
    return "Iron Sword";
  }
}

// Familia de guerreros (Familia 1)
class PlateArmor implements Armor {
  public String getMaterial() {
    return "Reinforced Steel";
  }
}

// Productos concretos para Mago
class Staff implements Weapon {
  public String getName() {
    return "Crystal Staff";
  }
}

// Familia de Magos (Familia 2)
class Tunic implements Armor {
  public String getMaterial() {
    return "Enchanted Silk";
  }
}

// Fabrica de fabricas (Abstract Factory)
interface EquipmentFactory {
  Weapon createWeapon();

  Armor createArmor();
}

// Fabricas concretas
class WarriorFactory implements EquipmentFactory {
  @Override
  public Weapon createWeapon() {
    return new Sword();
  }

  @Override
  public Armor createArmor() {
    return new PlateArmor();
  }
}

class MageFactory implements EquipmentFactory {
  @Override
  public Weapon createWeapon() {
    return new Staff();
  }

  @Override
  public Armor createArmor() {
    return new Tunic();
  }
}

// Aquí se une todo
public class Main {
  public static void main(String[] args) {
    // Equipando al Guerrero
    EquipmentFactory warriorFactory = new WarriorFactory();
    Weapon warriorWeapon = warriorFactory.createWeapon();
    Armor warriorArmor = warriorFactory.createArmor();

    System.out.println("--- Warrior Equipment ---");
    System.out.println("Weapon: " + warriorWeapon.getName());
    System.out.println("Armor: " + warriorArmor.getMaterial());

    System.out.println(); // Salto de línea

    // Equipando al Mago
    EquipmentFactory mageFactory = new MageFactory();
    Weapon mageWeapon = mageFactory.createWeapon();
    Armor mageArmor = mageFactory.createArmor();

    System.out.println("--- Mage Equipment ---");
    System.out.println("Weapon: " + mageWeapon.getName());
    System.out.println("Armor: " + mageArmor.getMaterial());
  }
}
