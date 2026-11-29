package views;

import javax.swing.*;
import java.awt.*;

/**
 * This class will be used to define the dashboard, its attributes and elements.
 * First begin by declaring the card layout and the JPanel as the main content panel.
 * The @attribute cardLayout attribute will help with stacking the other forms as it were
 * a deck of cards.
 */
public class DashboardView extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContentPanel;

    //constructor which sets the title, size of the main content panel
    //it will also be using helper methods to create the headers and sidebars
    //for readability
    //it will also create the main content
    public DashboardView() {
        setTitle("Lab Inventory Manager");
        setSize(1200,800);
        //set the layout of the dashboardView item as a borderlayout for
        //neat arrangement of elements (north,west,sout,east, and center)
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); //centers the window
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //boilerplate code to close the program

        /**
         * assembling the sections which will be handled by helper methods.
         * By using helper methods we keep the code readable and thus
         * maintainable. Each method returns a JPanel object with attributes
         * defined inside each method
         */
        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }

    //main function which will show the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DashboardView dashboard = new DashboardView();
            dashboard.setVisible(true);
        });
    }

    //helper function
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.blue);
        header.setPreferredSize(new Dimension(0, 60));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Physics Lab");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title, BorderLayout.WEST);
        return header;
    }

    //helper function to create Sidebar()
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS)); //stacks the elements
        sidebar.setBackground(Color.red);
        sidebar.setPreferredSize(new Dimension(100, 0));
        sidebar.setBorder(BorderFactory.createLineBorder(Color.black));

        //navigation items
        String[] navItems = {"Overview", "Report", "User", "Settings", "Help"};
        //for loop to show all buttons in the sidebar according to each view
        for (String item : navItems) {
            JButton navButton = new JButton(item);
            navButton.setMaximumSize(new Dimension(180, 40));
            navButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            navButton.setFocusPainted(false);
            //lambda function that adds a listener to each button so that it changes screen
            navButton.addActionListener(e -> cardLayout.show(mainContentPanel, item));
            sidebar.add(navButton); //actually adds the buttons to the JPanel
            sidebar.add(Box.createRigidArea(new Dimension(0, 10))); //adds spacing
        }
        return sidebar;
    }

    /**
     * Helper method to create the main content. This basically
     * adds the main content into the main Frame
     */
    private JPanel createMainContent() {
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        // 1. Overview Panel with KPI cards
        JPanel overviewPanel = new JPanel(new BorderLayout(20, 20));
        overviewPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel cardsGrid = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsGrid.setPreferredSize(new Dimension(0, 120));
        cardsGrid.add(createMetricCard("Placeholder", "Some Count", new Color(59, 130, 246)));
        cardsGrid.add(createMetricCard("Placeholder", "Some Count", new Color(16, 185, 129)));
        cardsGrid.add(createMetricCard("Placeholder", "Some Count", new Color(245, 158, 11)));

        overviewPanel.add(cardsGrid, BorderLayout.NORTH);
        overviewPanel.add(new JLabel("Main chart or data table goes here", SwingConstants.CENTER), BorderLayout.CENTER);

        // 2. Placeholder panels for other tabs
        JPanel reportsPanel = new JPanel();
        reportsPanel.add(new JLabel("Reports View"));

        JPanel inventoryPanel = new JPanel();
        inventoryPanel.add(new JLabel("Inventory"));

        JPanel settingsPanel = new JPanel();
        settingsPanel.add(new JLabel("Settings View"));

        /**
         * These methods will add the other views as JPanels to the main content
         * frame. In theory they should be shown bellow the tabs. I made placeholders
         * One I define the UI for the overview, inventory, etc, the first argument
         * (e.g. inventoryPanel) should be switched with new InventoryView.
         *
         * For example: mainContentPanel.add(New InventoryView(), "Inventory");
         */

        mainContentPanel.add(overviewPanel, "Overview");
        mainContentPanel.add(inventoryPanel, "Inventory");
        mainContentPanel.add(reportsPanel, "Report");
        mainContentPanel.add(settingsPanel, "Settings");

        return mainContentPanel;
    }
    //helper method to create cards in overviews
    private JPanel createMetricCard(String label, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, accent),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLbl = new JLabel(label);
        titleLbl.setForeground(Color.GRAY);
        titleLbl.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("SansSerif", Font.BOLD, 28));

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);
        return card;
    }
}
