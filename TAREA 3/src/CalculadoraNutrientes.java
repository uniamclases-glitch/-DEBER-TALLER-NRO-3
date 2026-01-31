import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Ingrediente {
    String nombre;
    String categoria;
    double kcalPor100g;
    double proteinaPor100g;
    double grasaPor100g;
    double carboPor100g;

    public Ingrediente(String nombre, String categoria, double kcal, double prot, double grasa, double carb) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.kcalPor100g = kcal;
        this.proteinaPor100g = prot;
        this.grasaPor100g = grasa;
        this.carboPor100g = carb;
    }
}

public class CalculadoraNutrientes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Base de datos de ingredientes (valores aproximados por 100g, 50 totales)
        Map<String, Ingrediente> ingredientes = new HashMap<>();
        
        // Frutas (10 totales)
        ingredientes.put("manzana", new Ingrediente("Manzana", "Fruta", 52, 0.3, 0.2, 14));
        ingredientes.put("platano", new Ingrediente("Plátano", "Fruta", 89, 1.1, 0.3, 23));
        ingredientes.put("naranja", new Ingrediente("Naranja", "Fruta", 49, 0.9, 0.1, 12.5));
        ingredientes.put("pera", new Ingrediente("Pera", "Fruta", 57, 0.4, 0.1, 15));
        ingredientes.put("uva", new Ingrediente("Uva", "Fruta", 69, 0.7, 0.2, 18));
        ingredientes.put("fresa", new Ingrediente("Fresa", "Fruta", 32, 0.7, 0.3, 7.7));
        ingredientes.put("kiwi", new Ingrediente("Kiwi", "Fruta", 61, 1.1, 0.5, 15));
        ingredientes.put("mango", new Ingrediente("Mango", "Fruta", 60, 0.8, 0.4, 15));
        ingredientes.put("piña", new Ingrediente("Piña", "Fruta", 50, 0.5, 0.1, 13));
        ingredientes.put("melon", new Ingrediente("Melón", "Fruta", 34, 0.8, 0.2, 8.2));
        
        // Verduras (10 totales)
        ingredientes.put("espinaca", new Ingrediente("Espinaca", "Verdura", 23, 2.9, 0.4, 3.6));
        ingredientes.put("zanahoria", new Ingrediente("Zanahoria", "Verdura", 41, 0.9, 0.2, 9.6));
        ingredientes.put("brocoli", new Ingrediente("Brócoli", "Verdura", 34, 2.8, 0.4, 6.6));
        ingredientes.put("lechuga", new Ingrediente("Lechuga", "Verdura", 15, 1.4, 0.2, 2.9));
        ingredientes.put("tomate", new Ingrediente("Tomate", "Verdura", 18, 0.9, 0.2, 3.9));
        ingredientes.put("pepino", new Ingrediente("Pepino", "Verdura", 15, 0.7, 0.1, 3.6));
        ingredientes.put("cebolla", new Ingrediente("Cebolla", "Verdura", 40, 1.1, 0.1, 9.3));
        ingredientes.put("ajo", new Ingrediente("Ajo", "Verdura", 149, 6.4, 0.5, 33));
        ingredientes.put("pimiento", new Ingrediente("Pimiento", "Verdura", 31, 1, 0.3, 7.4));
        ingredientes.put("coliflor", new Ingrediente("Coliflor", "Verdura", 25, 1.9, 0.3, 5.3));
        
        // Carnes (10 totales)
        ingredientes.put("pollo", new Ingrediente("Pollo", "Carne", 165, 31, 3.6, 0));
        ingredientes.put("res", new Ingrediente("Res", "Carne", 250, 26, 15, 0));
        ingredientes.put("cerdo", new Ingrediente("Cerdo", "Carne", 242, 27, 14, 0));
        ingredientes.put("salmon", new Ingrediente("Salmón", "Carne", 208, 22, 13, 0));
        ingredientes.put("pavo", new Ingrediente("Pavo", "Carne", 135, 30, 1, 0));
        ingredientes.put("cordero", new Ingrediente("Cordero", "Carne", 294, 25, 21, 0));
        ingredientes.put("jamon", new Ingrediente("Jamón", "Carne", 145, 21, 6, 0.5));
        ingredientes.put("atun", new Ingrediente("Atún", "Carne", 144, 25, 4.9, 0));
        ingredientes.put("ternera", new Ingrediente("Ternera", "Carne", 250, 26, 15, 0));
        ingredientes.put("conejo", new Ingrediente("Conejo", "Carne", 173, 33, 3.5, 0));
        
        // Cereales (10 totales)
        ingredientes.put("arroz", new Ingrediente("Arroz", "Cereal", 130, 2.7, 0.3, 28));
        ingredientes.put("avena", new Ingrediente("Avena", "Cereal", 379, 13.2, 6.5, 66.3));
        ingredientes.put("trigo", new Ingrediente("Trigo", "Cereal", 340, 12.6, 2.5, 71.2));
        ingredientes.put("maiz", new Ingrediente("Maíz", "Cereal", 86, 3.3, 1.4, 19));
        ingredientes.put("cebada", new Ingrediente("Cebada", "Cereal", 354, 12.5, 2.3, 73.5));
        ingredientes.put("quinoa", new Ingrediente("Quinoa", "Cereal", 368, 14.1, 6.1, 64.2));
        ingredientes.put("centeno", new Ingrediente("Centeno", "Cereal", 338, 9.8, 1.6, 75.9));
        ingredientes.put("sorgo", new Ingrediente("Sorgo", "Cereal", 339, 10.6, 3.3, 74.6));
        ingredientes.put("mijo", new Ingrediente("Mijo", "Cereal", 378, 11, 4.2, 72.8));
        ingredientes.put("amaranto", new Ingrediente("Amaranto", "Cereal", 371, 13.6, 7, 65.2));
        
        // Carbohidratos (10 totales)
        ingredientes.put("pan", new Ingrediente("Pan", "Carbohidrato", 265, 9, 3.2, 49));
        ingredientes.put("pasta", new Ingrediente("Pasta", "Carbohidrato", 157, 5.8, 0.9, 31));
        ingredientes.put("patata", new Ingrediente("Patata", "Carbohidrato", 77, 2, 0.1, 17));
        ingredientes.put("azucar", new Ingrediente("Azúcar", "Carbohidrato", 387, 0, 0, 100));
        ingredientes.put("miel", new Ingrediente("Miel", "Carbohidrato", 304, 0.3, 0, 82.4));
        ingredientes.put("harina", new Ingrediente("Harina", "Carbohidrato", 361, 10.3, 1, 76));
        ingredientes.put("galleta", new Ingrediente("Galleta", "Carbohidrato", 450, 6, 15, 70));
        ingredientes.put("tortilla", new Ingrediente("Tortilla", "Carbohidrato", 218, 5.7, 2.8, 44));
        ingredientes.put("pizza", new Ingrediente("Pizza", "Carbohidrato", 266, 11, 10, 33));
        ingredientes.put("chocolate", new Ingrediente("Chocolate", "Carbohidrato", 546, 7.7, 31, 61));
        
        // Factores para ingredientes no listados
        final double CAL_POR_CARBOHIDRATO = 4.0;
        final double CAL_POR_PROTEINA = 4.0;
        final double CAL_POR_GRASA = 9.0;
        final double PROTEINA_POR_PROTEINA = 1.0;
        final double GRASA_POR_GRASA = 0.9;
        final double CARBOHIDRATO_POR_CARBOHIDRATO = 1.0;
        
        // Bucle principal para continuidad
        while (true) {
            // Reiniciar totales para cada consulta
            double totalCalorias = 0;
            double totalProteinas = 0;
            double totalGrasas = 0;
            double totalCarbohidratos = 0;
            
            System.out.print("Ingrese el número de ingredientes: ");
            int numIngredientes = scanner.nextInt();
            scanner.nextLine();
            
            for (int i = 0; i < numIngredientes; i++) {
                System.out.println("Ingrediente " + (i + 1) + ":");
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine().toLowerCase();
                
                if (ingredientes.containsKey(nombre)) {
                    Ingrediente ing = ingredientes.get(nombre);
                    System.out.print("Cantidad en gramos: ");
                    double gramos = scanner.nextDouble();
                    scanner.nextLine();
                    
                    // Calcular proporcionalmente
                    double factor = gramos / 100.0;
                    totalCalorias += ing.kcalPor100g * factor;
                    totalProteinas += ing.proteinaPor100g * factor;
                    totalGrasas += ing.grasaPor100g * factor;
                    totalCarbohidratos += ing.carboPor100g * factor;
                    
                    System.out.println("Categoría: " + ing.categoria);
                } else {
                    // Ingrediente no encontrado, usar método original
                    System.out.println("Ingrediente no encontrado en la base de datos. Ingrese manualmente.");
                    System.out.print("Cantidad en gramos: ");
                    double gramos = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Grupo (caloria, proteina, grasa, carbohidrato): ");
                    String grupo = scanner.nextLine().toLowerCase();
                    
                    switch (grupo) {
                        case "caloria":
                            totalCalorias += gramos * CAL_POR_CARBOHIDRATO;
                            totalCarbohidratos += gramos * CARBOHIDRATO_POR_CARBOHIDRATO;
                            break;
                        case "proteina":
                            totalCalorias += gramos * CAL_POR_PROTEINA;
                            totalProteinas += gramos * PROTEINA_POR_PROTEINA;
                            break;
                        case "grasa":
                            totalCalorias += gramos * CAL_POR_GRASA;
                            totalGrasas += gramos * GRASA_POR_GRASA;
                            break;
                        case "carbohidrato":
                            totalCalorias += gramos * CAL_POR_CARBOHIDRATO;
                            totalCarbohidratos += gramos * CARBOHIDRATO_POR_CARBOHIDRATO;
                            break;
                        default:
                            System.out.println("Grupo no reconocido. Saltando ingrediente.");
                            continue;
                    }
                }
            }
            
            // Mostrar totales
            System.out.println("\n--- Resumen Nutricional ---");
            System.out.printf("Calorías totales: %.2f kcal\n", totalCalorias);
            System.out.printf("Proteínas totales: %.2f g\n", totalProteinas);
            System.out.printf("Grasas totales: %.2f g\n", totalGrasas);
            System.out.printf("Carbohidratos totales: %.2f g\n", totalCarbohidratos);
            
            // Evaluar aceptabilidad (corregida: calorías en rango Y al menos 2 macronutrientes en rango)
            boolean kcalEnRango = totalCalorias >= 300 && totalCalorias <= 700;
            boolean protEnRango = totalProteinas >= 15 && totalProteinas <= 40;
            boolean grasaEnRango = totalGrasas >= 10 && totalGrasas <= 30;
            boolean carbEnRango = totalCarbohidratos >= 40 && totalCarbohidratos <= 100;
            
            int macronutrientesEnRango = 0;
            if (protEnRango) macronutrientesEnRango++;
            if (grasaEnRango) macronutrientesEnRango++;
            if (carbEnRango) macronutrientesEnRango++;
            
            boolean aceptable = (totalCalorias > 0) && kcalEnRango && (macronutrientesEnRango >= 2);
            
            System.out.println("\n¿Es aceptable el valor nutricional? " + (aceptable ? "Sí" : "No"));
            
            // Preguntar si continuar
            System.out.print("\n¿Desea calcular otra comida? (sí/no): ");
            String continuar = scanner.nextLine().toLowerCase();
            if (!continuar.equals("sí") && !continuar.equals("si")) {
                break; // Salir del bucle
            }
        }
        
        System.out.println("¡Gracias por usar la calculadora nutricional!");
        scanner.close();
    }
}