/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectofinal;
import javax.swing.JOptionPane;

// prueba commit hacia github... BORRAR

/**
 *
 * @author munojuan
 */
public class ProyectoFinal {
    
    // Se declaran únicamente los dos usuarios iniciales obligatorios
    
    static Usuario administrador;
    static Usuario tecnico;

    public static void main(String[] args) {
        
        cargarUsuariosIniciales();
        
        boolean sistemaActivo = true;
        
        while (sistemaActivo) {
            
            Usuario usuarioActual = iniciarSesion();
            
            if (usuarioActual.getRol() == Rol.ADMINISTRADOR) {
                
                sistemaActivo = menuAdministrador();
            }
            
            else {
                sistemaActivo = menuTecnico(usuarioActual);
            }
        }
        
    }
    
    // Carga los dos usuarios obligatorios del sistema.
    
    public static void cargarUsuariosIniciales() {
        
        administrador = new Usuario(
                "A-200",
                "Administrador",
                "admin",
                "AG123456",
                EstadoUsuario.ACTIVO,
                Rol.ADMINISTRADOR
                );
        
        tecnico = new Usuario(
                
                "T-100",
                "Juan García",
                "juan123",
                "JG123456",
                EstadoUsuario.ACTIVO,
                Rol.TECNICO
                );
    }
    
    // Valida usuario, estado y clave.
    
    public static Usuario iniciarSesion() {
        
        Usuario usuarioEncontrado = null;
        
        while (usuarioEncontrado == null) {
            
            String usuario = JOptionPane.showInputDialog("Ingrese el usuario:");
            usuarioEncontrado = buscarUsuarioPorNombre(usuario);
            
            if (usuarioEncontrado == null) {
                JOptionPane.showMessageDialog(null, "Usuario no existe");
            }
            
            else if (usuarioEncontrado.getEstado() == EstadoUsuario.INACTIVO) {
                JOptionPane.showMessageDialog(null, "Usuario inactivo");
                usuarioEncontrado = null;
            }
            
            else {
                String clave = JOptionPane.showInputDialog("Ingrese la clave:");
                
                if (!usuarioEncontrado.getClave().equals(clave)) {
                    JOptionPane.showMessageDialog(null, "Clave incorrecta");
                    usuarioEncontrado = null;
                }
            }
        }
        
        return usuarioEncontrado;
    }
    
    // Busca únicamente entre los usuarios iniciales.
    
    public static Usuario buscarUsuarioPorNombre(String usuario) {
        
        if (administrador.getUsuario().equalsIgnoreCase(usuario)) {
            return administrador;
        }

        if (tecnico.getUsuario().equalsIgnoreCase(usuario)) {
            return tecnico;
        }

        return null;
        
    }
    
    // Menú completo del Administrador.
    
     public static boolean menuAdministrador() {
         boolean sesionActiva = true;
         
         while (sesionActiva) {
             
             String opcion = JOptionPane.showInputDialog(
                    "MENÚ ADMINISTRADOR\n\n"
                    + "1. Generar datos\n"
                    + "2. Mostrar clientes\n"
                    + "3. Mostrar usuarios\n"
                    + "4. Mostrar órdenes de servicios\n"
                    + "5. Agregar nuevo cliente\n"
                    + "6. Agregar nuevo usuario\n"
                    + "7. Crear orden de servicio\n"
                    + "8. Buscar cliente\n"
                    + "9. Buscar usuario\n"
                    + "10. Buscar orden de servicio\n"
                    + "11. Cerrar sesión\n"
                    + "12. Salir del sistema"
             );
             
             switch (opcion) {
                case "1":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Generar datos");
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Mostrar clientes");
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Mostrar usuarios");
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Mostrar órdenes de servicios");
                    break;
                case "5":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Agregar nuevo cliente");
                    break;
                case "6":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Agregar nuevo usuario");
                    break;
                case "7":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Crear orden de servicio");
                    break;
                case "8":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Buscar cliente");
                    break;
                case "9":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Buscar usuario");
                    break;
                case "10":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Buscar orden de servicio");
                    break;
                case "11":
                    sesionActiva = false;
                    break;
                case "12":
                    return false;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }   
         }
         
         return true;
    }
     
    // Menú completo del Tecnico
     
     public static boolean menuTecnico(Usuario tecnicoActual) {
         
         boolean sesionActiva = true;
         
         while (sesionActiva) {
             
             String opcion = JOptionPane.showInputDialog(
                "MENÚ TÉCNICO\n\n"
                + "1. Mostrar órdenes de servicios\n"
                + "2. Buscar orden de servicio\n"
                + "3. Cerrar sesión\n"
                + "4. Salir del sistema"
                );
             
             switch (opcion) {
                 
                 case "1":
                     JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Mostrar órdenes del técnico");
                     break;

                case "2":
                    JOptionPane.showMessageDialog(null, "Opción pendiente de implementar: Buscar orden de servicio");
                    break;

                case "3":
                    sesionActiva = false;
                    break;

                case "4":
                    return false;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
             }
        }
         
        return true; 
     }     
}
         

         
