package py.edu.facitec.reutilizacion.ventana;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import py.edu.facitec.reutilizacion.toolbar.MiToolbar;

public abstract class VentanaGenericaFerreteria extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField tBuscador;
	private JTable tablaProductos;  // Solo UNA tabla principal
	private JPanel panelFormulario;
	private MiToolbar miToolbar;
	private JScrollPane scrollTabla;  // ScrollPane para la tabla

	public VentanaGenericaFerreteria() {
		setTitle(getTitulo());
		setBounds(100, 100, 1200, 720);  // Aumenté el ancho para mejor visualización
		setLocationRelativeTo(null);
		setModal(true);
		getContentPane().setLayout(new BorderLayout());
		
		contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(10, 10));  // Espaciado entre paneles
		
		// ========== PANEL IZQUIERDO: FORMULARIO ==========
		panelFormulario = new JPanel();
		panelFormulario.setBorder(new TitledBorder(null, getTituloFormulario(), 
			TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelFormulario.setLayout(null);  // Layout absoluto para el formulario
		
		// ========== PANEL DERECHO: TABLA DE RESULTADOS ==========
		JPanel panelTabla = new JPanel();
		panelTabla.setBorder(new TitledBorder(null, " Lista de Productos", 
			TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelTabla.setLayout(new BorderLayout());
		
		// Crear la tabla dentro de un JScrollPane
		tablaProductos = new JTable();
		scrollTabla = new JScrollPane(tablaProductos);
		panelTabla.add(scrollTabla, BorderLayout.CENTER);
		
		// ========== PANEL SUPERIOR: BUSCADOR ==========
		JPanel panelBuscador = new JPanel();
		panelBuscador.setBorder(new TitledBorder(null, " Buscar Productos", 
			TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelBuscador.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
		
		tBuscador = new JTextField();
		tBuscador.setColumns(40);
		tBuscador.setToolTipText("Escribe para buscar...");
		panelBuscador.add(tBuscador);
		
		// ========== DISTRIBUCIÓN CON SPLIT ==========
		// Panel izquierdo (formulario + buscador)
		JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 10));
		panelIzquierdo.add(panelBuscador, BorderLayout.NORTH);
		panelIzquierdo.add(panelFormulario, BorderLayout.CENTER);
		
		// Dividir la pantalla en izquierda (formulario) y derecha (tabla)
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, 
			panelIzquierdo, panelTabla);
		splitPane.setDividerLocation(450);  // Ancho del panel izquierdo
		splitPane.setResizeWeight(0.3);     // 30% izquierdo, 70% derecho
		splitPane.setContinuousLayout(true);
		
		contentPanel.add(splitPane, BorderLayout.CENTER);
		
		// ========== PANEL DE BOTONES (ABAJO) ==========
		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		miToolbar = new MiToolbar();
		buttonPane.add(miToolbar);
	}
	
	// Método para mostrar mensaje de éxito al guardar
	protected void mostrarMensajeGuardadoExitoso(String mensaje) {
		javax.swing.JOptionPane.showMessageDialog(
			this,
			mensaje,
			" ¡Éxito! ",
			javax.swing.JOptionPane.INFORMATION_MESSAGE
		);
	}
	
	protected void mostrarMensajeError(String mensaje) {
		javax.swing.JOptionPane.showMessageDialog(
			this,
			" " + mensaje,
			"¡Ups! Algo salió mal",
			javax.swing.JOptionPane.ERROR_MESSAGE
		);
	}
	
	// MÉTODOS ABSTRACTOS
	protected abstract String getTitulo();
	protected abstract String getTituloFormulario();
	
	// GETTERS
	public JTable getTablaProductos() {
		return tablaProductos;
	}
	
	public JTextField gettBuscador() {
		return tBuscador;
	}
	
	public JPanel getPanelFormulario() {
		return panelFormulario;
	}
	
	public MiToolbar getMiToolbar() {
		return miToolbar;
	}
	
	public JScrollPane getScrollTabla() {
		return scrollTabla;
	}
	
	// MÉTODO PARA ACTUALIZAR LA TABLA (será usado por las clases hijas)
	protected void setModeloTabla(javax.swing.table.TableModel model) {
		tablaProductos.setModel(model);
	}
}