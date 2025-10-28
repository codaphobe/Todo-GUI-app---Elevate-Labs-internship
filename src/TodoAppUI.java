import com.sun.tools.jconsole.JConsoleContext;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TodoAppUI {

    private JFrame frame;
    private JPanel headerPanel,contentPanel,footerPanel;
    private DefaultTableModel tableModel;
    private JTable table;

    // Form fields
    private JTextField taskNameField;
    private JComboBox<String> statusCombo;
    private JComboBox<String> priorityCombo;
    private JTextField descriptionField;

    public TodoAppUI(){
        initializeUI();
    }

    private void initializeUI(){
        frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setLayout(new BorderLayout(10,10));
        frame.setLocationRelativeTo(null);



        //Header Panel
        headerPanel = new JPanel();
        headerPanel.setBackground(new Color(60,63,65));
        JLabel headerLabel = new JLabel("Task Manager");
        headerLabel.setFont(new Font("SansSerif",Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        //Table setup
        String[] columnNames = {"Task Name", "Status", "Priority", "Description", "Action"};
        tableModel = new DefaultTableModel(columnNames,0){
            @Override
            public boolean isCellEditable(int row,int column){
                return column==1 || column==4;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getColumnModel().getColumn(0).setPreferredWidth(150);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(350);
        table.getColumnModel().getColumn(4).setPreferredWidth(150);

        table.getColumn("Action").setCellRenderer(new ButtonRenderer());
        table.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));

        // Add ComboBox editor for Status column
        String[] statuses = {"Not Started", "In Progress", "Completed"};
        JComboBox<String> statusComboBox = new JComboBox<>(statuses);
        table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(statusComboBox));

        statusComboBox.addActionListener(e -> table.repaint());

        table.setDefaultRenderer(Object.class, new TableCellRenderer() {
            private DefaultTableCellRenderer defaultRenderer = new DefaultTableCellRenderer();

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = defaultRenderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = (String) table.getValueAt(row, 1);

                Color bgColor;
                if ("Completed".equalsIgnoreCase(status))
                    bgColor = new Color(198, 239, 206);
                else if ("In Progress".equalsIgnoreCase(status))
                    bgColor = new Color(255, 231, 132);
                else if ("Not Started".equalsIgnoreCase(status))
                    bgColor = new Color(253, 137, 152);
                else
                    bgColor = Color.WHITE;

                c.setBackground(bgColor);
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);

        //Content Panel
        contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        frame.setLayout(new BorderLayout());
        contentPanel.add(scrollPane,BorderLayout.CENTER);

        //Footer Panel
        footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));

        taskNameField = new JTextField(10);
        statusCombo = new JComboBox<>(new String[]{"Not Started", "In Progress", "Completed"});
        priorityCombo = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        descriptionField = new JTextField(15);

        JButton addTaskBtn = new JButton("Add Task");
        addTaskBtn.setBackground(new Color(76, 175, 80));
        addTaskBtn.setForeground(Color.WHITE);

        footerPanel.add(new JLabel("Task:"));
        footerPanel.add(taskNameField);
        footerPanel.add(new JLabel("Status:"));
        footerPanel.add(statusCombo);
        footerPanel.add(new JLabel("Priority:"));
        footerPanel.add(priorityCombo);
        footerPanel.add(new JLabel("Description:"));
        footerPanel.add(descriptionField);
        footerPanel.add(addTaskBtn);

        // === ADD BUTTON LOGIC ===
        addTaskBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = taskNameField.getText().trim();
                String status = (String) statusCombo.getSelectedItem();
                String priority = (String) priorityCombo.getSelectedItem();
                String desc = descriptionField.getText().trim();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Task name cannot be empty.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Add new task to table
                tableModel.addRow(new Object[]{name, status, priority, desc, "Delete"});

                // Reset form
                taskNameField.setText("");
                descriptionField.setText("");
                statusCombo.setSelectedIndex(0);
                priorityCombo.setSelectedIndex(0);
            }
        });

        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(contentPanel, BorderLayout.CENTER);
        frame.add(footerPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {

        public ButtonRenderer(){
            setOpaque(true);
            setText("Delete");
            setBackground(new Color(111, 41, 238));
            setForeground(Color.WHITE);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor{
        private JButton button;
        private boolean clicked;
        private int row;

        public ButtonEditor(JCheckBox checkbox){
            super(checkbox);
            button = new JButton("Delete Task");
            button.setBackground(new Color(230, 57, 70));
            button.setForeground(Color.WHITE);

            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int col) {
            this.row = row;
            clicked = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (clicked) {
                SwingUtilities.invokeLater(() -> {
                    ((DefaultTableModel) table.getModel()).removeRow(row);
                });
            }
            clicked = false;
            return "Delete";
        }

        @Override
        public boolean stopCellEditing() {
            clicked = false;
            return super.stopCellEditing();
        }
    }
}

