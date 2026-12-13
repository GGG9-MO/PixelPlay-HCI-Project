import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PixelPlayApp extends JFrame {
    private static final Color BG = new Color(20, 18, 31);
    private static final Color PANEL = new Color(34, 30, 49);
    private static final Color PURPLE = new Color(126, 87, 194);
    private static final Color TEXT = new Color(245, 243, 250);
    private static final Color MUTED = new Color(185, 178, 202);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainCards = new JPanel(cardLayout);
    private final List<Game> games = new ArrayList<>();
    private final List<Game> cart = new ArrayList<>();
    private final List<Game> orders = new ArrayList<>();

    private JLabel cartCountLabel;
    private JPanel browseResults;
    private JTextField searchField;
    private JComboBox<String> platformFilter;
    private Game selectedGame;

    public PixelPlayApp() {
        super("PixelPlay - Digital Game Store");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 720);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);

        addSampleGames();

        mainCards.add(createLoginScreen(), "LOGIN");
        mainCards.add(createHomeScreen(), "HOME");
        mainCards.add(createBrowseScreen(), "BROWSE");
        mainCards.add(createDetailsScreen(), "DETAILS");
        mainCards.add(createCartScreen(), "CART");
        mainCards.add(createOrdersScreen(), "ORDERS");

        setContentPane(mainCards);
        showScreen("LOGIN");
    }

    private void addSampleGames() {
        games.add(new Game("Shadow Quest", "PS5", 49.99, 39.99, 4.8,
                "An action adventure game with an exciting story.", true, true));
        games.add(new Game("Galaxy Racers", "PC", 29.99, 0, 4.5,
                "A fast racing game with competitive tracks.", false, false));
        games.add(new Game("Kingdom Rise", "PC", 59.99, 49.99, 4.7,
                "Explore a fantasy world and build your kingdom.", true, true));
        games.add(new Game("Neon Fighters", "Xbox", 39.99, 0, 4.2,
                "A colorful fighting game for competitive players.", false, false));
        games.add(new Game("The Last Frontier", "PS5", 69.99, 0, 4.9,
                "A story-driven adventure in a distant world.", false, true));
        games.add(new Game("Pixel Warriors", "PC", 19.99, 14.99, 4.3,
                "A popular independent action game.", true, false));
    }

    private JPanel createLoginScreen() {
        JPanel page = basePanel(new BorderLayout());
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(90, 280, 90, 280));

        JLabel logo = title("PixelPlay", 38);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = mutedLabel("YOUR DIGITAL GAME STORE");
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField email = new JTextField();
        styleField(email);
        email.setMaximumSize(new Dimension(420, 42));
        JPasswordField password = new JPasswordField();
        styleField(password);
        password.setMaximumSize(new Dimension(420, 42));

        JButton login = primaryButton("Login");
        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        login.addActionListener(e -> showScreen("HOME"));

        JLabel note = mutedLabel("Demo project - no real account is required.");
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(logo);
        center.add(Box.createVerticalStrut(8));
        center.add(subtitle);
        center.add(Box.createVerticalStrut(35));
        center.add(leftLabel("Email Address"));
        center.add(Box.createVerticalStrut(6));
        center.add(email);
        center.add(Box.createVerticalStrut(16));
        center.add(leftLabel("Password"));
        center.add(Box.createVerticalStrut(6));
        center.add(password);
        center.add(Box.createVerticalStrut(24));
        center.add(login);
        center.add(Box.createVerticalStrut(18));
        center.add(note);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private JPanel createHomeScreen() {
        JPanel page = basePanel(new BorderLayout(0, 18));
        page.add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(18, 28, 24, 28));

        JLabel welcome = title("Welcome to PixelPlay", 27);
        content.add(welcome);
        content.add(Box.createVerticalStrut(5));
        content.add(mutedLabel("Discover games, weekly offers, and popular titles."));
        content.add(Box.createVerticalStrut(20));

        JPanel offer = new JPanel(new BorderLayout(12, 8));
        offer.setBackground(new Color(64, 43, 99));
        offer.setBorder(new EmptyBorder(20, 22, 20, 22));
        JLabel offerTitle = title("WEEKLY OFFERS", 23);
        JLabel offerText = new JLabel("Find selected games at special prices this week.");
        offerText.setForeground(TEXT);
        JButton browseOffers = primaryButton("Browse Offers");
        browseOffers.addActionListener(e -> {
            showScreen("BROWSE");
            platformFilter.setSelectedItem("All Platforms");
            searchField.setText("");
            refreshBrowse(true);
        });
        JPanel offerWords = new JPanel();
        offerWords.setOpaque(false);
        offerWords.setLayout(new BoxLayout(offerWords, BoxLayout.Y_AXIS));
        offerWords.add(offerTitle);
        offerWords.add(Box.createVerticalStrut(7));
        offerWords.add(offerText);
        offer.add(offerWords, BorderLayout.CENTER);
        offer.add(browseOffers, BorderLayout.EAST);
        content.add(offer);
        content.add(Box.createVerticalStrut(24));

        content.add(sectionHeading("Popular Games"));
        JPanel popular = new JPanel(new GridLayout(1, 3, 14, 0));
        popular.setOpaque(false);
        for (Game game : games.subList(0, 3)) popular.add(gameCard(game));
        content.add(Box.createVerticalStrut(10));
        content.add(popular);
        content.add(Box.createVerticalStrut(22));
        content.add(sectionHeading("Popular Exclusive Games"));
        JPanel exclusive = new JPanel(new GridLayout(1, 3, 14, 0));
        exclusive.setOpaque(false);
        int added = 0;
        for (Game game : games) {
            if (game.exclusive && added < 3) {
                exclusive.add(gameCard(game));
                added++;
            }
        }
        content.add(Box.createVerticalStrut(10));
        content.add(exclusive);

        page.add(new JScrollPane(content), BorderLayout.CENTER);
        page.add(createNavigation(), BorderLayout.SOUTH);
        return page;
    }

    private JPanel createBrowseScreen() {
        JPanel page = basePanel(new BorderLayout(0, 12));
        page.add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(22, 28, 20, 28));

        JLabel heading = title("Search & Categories", 27);
        searchField = new JTextField();
        styleField(searchField);
        searchField.setPreferredSize(new Dimension(300, 40));
        searchField.setToolTipText("Search games by name");

        platformFilter = new JComboBox<>(new String[]{
                "All Platforms", "PC", "PS5", "Xbox", "Weekly Offers", "Exclusive Games"
        });
        styleCombo(platformFilter);

        JButton searchButton = primaryButton("Search");
        searchButton.addActionListener(e -> refreshBrowse(false));

        JPanel controls = new JPanel(new BorderLayout(10, 10));
        controls.setOpaque(false);
        controls.add(searchField, BorderLayout.CENTER);
        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightControls.setOpaque(false);
        rightControls.add(platformFilter);
        rightControls.add(searchButton);
        controls.add(rightControls, BorderLayout.EAST);

        JPanel top = new JPanel(new BorderLayout(0, 14));
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);

        browseResults = new JPanel(new GridLayout(0, 3, 14, 14));
        browseResults.setOpaque(false);
        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(browseResults), BorderLayout.CENTER);

        page.add(content, BorderLayout.CENTER);
        page.add(createNavigation(), BorderLayout.SOUTH);
        refreshBrowse(true);
        return page;
    }

    private JPanel createDetailsScreen() {
        JPanel page = basePanel(new BorderLayout());
        page.add(createHeader(), BorderLayout.NORTH);
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(45, 80, 45, 80));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel name = title("Game Details", 30);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel platform = mutedLabel("Platform: PC / PS5 / Xbox");
        platform.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel price = title("$0.00", 25);
        price.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel description = new JLabel("Game description");
        description.setForeground(TEXT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel rating = new JLabel("Rating: ★★★★★");
        rating.setForeground(new Color(255, 205, 90));
        rating.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton add = primaryButton("Add to Cart");
        add.setAlignmentX(Component.LEFT_ALIGNMENT);
        add.addActionListener(e -> {
            if (selectedGame != null) {
                cart.add(selectedGame);
                updateCartCount();
                JOptionPane.showMessageDialog(this, "Game added to your cart.");
                showScreen("CART");
            }
        });
        JButton back = secondaryButton("Back to Games");
        back.setAlignmentX(Component.LEFT_ALIGNMENT);
        back.addActionListener(e -> showScreen("BROWSE"));

        page.add(content, BorderLayout.CENTER);
        content.add(name);
        content.add(Box.createVerticalStrut(15));
        content.add(platform);
        content.add(Box.createVerticalStrut(15));
        content.add(price);
        content.add(Box.createVerticalStrut(15));
        content.add(description);
        content.add(Box.createVerticalStrut(15));
        content.add(rating);
        content.add(Box.createVerticalStrut(30));
        content.add(add);
        content.add(Box.createVerticalStrut(10));
        content.add(back);
        page.add(createNavigation(), BorderLayout.SOUTH);

        // Update the visible details whenever this screen is opened.
        page.putClientProperty("nameLabel", name);
        page.putClientProperty("platformLabel", platform);
        page.putClientProperty("priceLabel", price);
        page.putClientProperty("descriptionLabel", description);
        page.putClientProperty("ratingLabel", rating);
        return page;
    }

    private JPanel createCartScreen() {
        JPanel page = basePanel(new BorderLayout(0, 12));
        page.add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(25, 35, 25, 35));
        JLabel heading = title("My Shopping Cart", 27);
        JPanel cartItems = new JPanel();
        cartItems.setOpaque(false);
        cartItems.setLayout(new BoxLayout(cartItems, BoxLayout.Y_AXIS));
        JLabel totalLabel = title("Total: $0.00", 22);

        JButton checkout = primaryButton("Checkout");
        checkout.addActionListener(e -> completeCheckout(cartItems, totalLabel));
        JButton clear = secondaryButton("Clear Cart");
        clear.addActionListener(e -> {
            cart.clear();
            refreshCart(cartItems, totalLabel);
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        bottom.setOpaque(false);
        bottom.add(clear);
        bottom.add(totalLabel);
        bottom.add(checkout);

        content.add(heading, BorderLayout.NORTH);
        content.add(new JScrollPane(cartItems), BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);
        page.add(content, BorderLayout.CENTER);
        page.add(createNavigation(), BorderLayout.SOUTH);

        page.putClientProperty("cartItems", cartItems);
        page.putClientProperty("totalLabel", totalLabel);
        refreshCart(cartItems, totalLabel);
        return page;
    }

    private JPanel createOrdersScreen() {
        JPanel page = basePanel(new BorderLayout(0, 12));
        page.add(createHeader(), BorderLayout.NORTH);
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(25, 35, 25, 35));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.add(title("Order History", 27));
        content.add(Box.createVerticalStrut(15));
        content.add(mutedLabel("Your completed demo orders will appear here."));
        page.add(content, BorderLayout.CENTER);
        page.add(createNavigation(), BorderLayout.SOUTH);
        page.putClientProperty("ordersContent", content);
        refreshOrders(content);
        return page;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(new EmptyBorder(14, 25, 14, 25));
        JLabel logo = title("PixelPlay", 24);
        JButton cartButton = secondaryButton("Cart");
        cartCountLabel = new JLabel("0");
        cartCountLabel.setForeground(TEXT);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        JButton home = secondaryButton("Home");
        home.addActionListener(e -> showScreen("HOME"));
        cartButton.addActionListener(e -> showScreen("CART"));
        right.add(home);
        right.add(cartButton);
        right.add(cartCountLabel);
        header.add(logo, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    private JPanel createNavigation() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 22, 12));
        nav.setBackground(PANEL);
        JButton home = navButton("Home");
        JButton browse = navButton("Search");
        JButton cart = navButton("Cart");
        JButton orders = navButton("Orders");
        home.addActionListener(e -> showScreen("HOME"));
        browse.addActionListener(e -> {
            showScreen("BROWSE");
            refreshBrowse(true);
        });
        cart.addActionListener(e -> showScreen("CART"));
        orders.addActionListener(e -> {
            showScreen("ORDERS");
            refreshOrders((JPanel) ((JPanel) mainCards.getComponent(5)).getClientProperty("ordersContent"));
        });
        nav.add(home);
        nav.add(browse);
        nav.add(cart);
        nav.add(orders);
        return nav;
    }

    private JPanel gameCard(Game game) {
        JPanel card = new JPanel();
        card.setBackground(PANEL);
        card.setBorder(new LineBorder(new Color(75, 65, 95), 1, true));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel icon = new JLabel("🎮", SwingConstants.CENTER);
        icon.setFont(new Font("Dialog", Font.PLAIN, 35));
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel name = new JLabel(game.name);
        name.setForeground(TEXT);
        name.setFont(new Font("SansSerif", Font.BOLD, 16));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel platform = mutedLabel("Platform: " + game.platform);
        platform.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel price = new JLabel(game.displayPrice());
        price.setForeground(new Color(190, 160, 255));
        price.setFont(new Font("SansSerif", Font.BOLD, 15));
        price.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton details = secondaryButton("View Details");
        details.setAlignmentX(Component.LEFT_ALIGNMENT);
        details.addActionListener(e -> openDetails(game));

        card.add(icon);
        card.add(Box.createVerticalStrut(8));
        card.add(name);
        card.add(Box.createVerticalStrut(5));
        card.add(platform);
        card.add(Box.createVerticalStrut(7));
        card.add(price);
        card.add(Box.createVerticalStrut(10));
        card.add(details);
        return card;
    }

    private void openDetails(Game game) {
        selectedGame = game;
        JPanel details = (JPanel) mainCards.getComponent(3);
        ((JLabel) details.getClientProperty("nameLabel")).setText(game.name);
        ((JLabel) details.getClientProperty("platformLabel")).setText("Platform: " + game.platform);
        ((JLabel) details.getClientProperty("priceLabel")).setText(game.displayPrice());
        ((JLabel) details.getClientProperty("descriptionLabel")).setText(game.description);
        ((JLabel) details.getClientProperty("ratingLabel")).setText("Rating: " + game.rating + " / 5");
        showScreen("DETAILS");
    }

    private void refreshBrowse(boolean showAll) {
        if (browseResults == null || searchField == null || platformFilter == null) return;
        browseResults.removeAll();
        String query = searchField.getText().trim().toLowerCase();
        String filter = String.valueOf(platformFilter.getSelectedItem());
        int count = 0;
        for (Game game : games) {
            boolean matchesText = game.name.toLowerCase().contains(query);
            boolean matchesPlatform =
                    filter.equals("All Platforms") ||
                    filter.equals(game.platform) ||
                    (filter.equals("Weekly Offers") && game.discounted()) ||
                    (filter.equals("Exclusive Games") && game.exclusive);
            if (matchesText && matchesPlatform) {
                browseResults.add(gameCard(game));
                count++;
            }
        }
        if (count == 0) {
            JLabel empty = mutedLabel("No games found. Try another search or category.");
            browseResults.add(empty);
        }
        browseResults.revalidate();
        browseResults.repaint();
    }

    private void refreshCart(JPanel cartItems, JLabel totalLabel) {
        cartItems.removeAll();
        double total = 0;
        if (cart.isEmpty()) {
            cartItems.add(mutedLabel("Your cart is empty."));
        } else {
            for (Game game : cart) {
                JPanel row = new JPanel(new BorderLayout(10, 5));
                row.setBackground(PANEL);
                row.setBorder(new EmptyBorder(12, 14, 12, 14));
                JLabel item = new JLabel(game.name + "  |  " + game.platform);
                item.setForeground(TEXT);
                JLabel price = new JLabel(String.format("$%.2f", game.currentPrice()));
                price.setForeground(TEXT);
                row.add(item, BorderLayout.CENTER);
                row.add(price, BorderLayout.EAST);
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
                cartItems.add(row);
                cartItems.add(Box.createVerticalStrut(8));
                total += game.currentPrice();
            }
        }
        totalLabel.setText(String.format("Total: $%.2f", total));
        updateCartCount();
        cartItems.revalidate();
        cartItems.repaint();
    }

    private void completeCheckout(JPanel cartItems, JLabel totalLabel) {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty. Add a game first.");
            return;
        }
        double total = cart.stream().mapToDouble(Game::currentPrice).sum();
        orders.addAll(cart);
        cart.clear();
        updateCartCount();
        refreshCart(cartItems, totalLabel);
        JPanel ordersPanel = (JPanel) ((JPanel) mainCards.getComponent(5)).getClientProperty("ordersContent");
        refreshOrders(ordersPanel);
        JOptionPane.showMessageDialog(this,
                "Order Confirmed!\nDemo purchase only - no real payment.\nTotal: $" +
                        String.format("%.2f", total),
                "PixelPlay", JOptionPane.INFORMATION_MESSAGE);
        showScreen("ORDERS");
    }

    private void refreshOrders(JPanel content) {
        if (content == null) return;
        content.removeAll();
        content.add(title("Order History", 27));
        content.add(Box.createVerticalStrut(15));
        if (orders.isEmpty()) {
            content.add(mutedLabel("No completed orders yet."));
        } else {
            for (Game game : orders) {
                JLabel item = new JLabel("✓  " + game.name + "  -  " +
                        String.format("$%.2f", game.currentPrice()));
                item.setForeground(TEXT);
                item.setBorder(new EmptyBorder(8, 5, 8, 5));
                content.add(item);
            }
        }
        content.revalidate();
        content.repaint();
    }

    private void updateCartCount() {
        if (cartCountLabel != null) cartCountLabel.setText("Items: " + cart.size());
    }

    private void showScreen(String name) {
        cardLayout.show(mainCards, name);
        if (name.equals("CART")) {
            JPanel cartPanel = (JPanel) mainCards.getComponent(4);
            refreshCart((JPanel) cartPanel.getClientProperty("cartItems"),
                    (JLabel) cartPanel.getClientProperty("totalLabel"));
        } else if (name.equals("ORDERS")) {
            JPanel ordersPanel = (JPanel) mainCards.getComponent(5);
            refreshOrders((JPanel) ordersPanel.getClientProperty("ordersContent"));
        }
    }

    private JPanel basePanel(java.awt.LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(BG);
        return panel;
    }

    private JLabel title(String text, int size) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT);
        label.setFont(new Font("SansSerif", Font.BOLD, size));
        return label;
    }

    private JLabel mutedLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return label;
    }

    private JLabel leftLabel(String text) {
        JLabel label = mutedLabel(text);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel sectionHeading(String text) {
        return title(text, 20);
    }

    private JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(PURPLE);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(TEXT);
        button.setBackground(new Color(65, 57, 83));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 14, 8, 14));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton navButton(String text) {
        JButton button = secondaryButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        return button;
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(47, 42, 62));
        field.setForeground(TEXT);
        field.setCaretColor(TEXT);
        field.setBorder(new LineBorder(new Color(90, 78, 112), 1, true));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setBackground(new Color(47, 42, 62));
        combo.setForeground(TEXT);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
    }

    private static class Game {
        String name;
        String platform;
        double price;
        double salePrice;
        double rating;
        String description;
        boolean hasDiscount;
        boolean exclusive;

        Game(String name, String platform, double price, double salePrice,
             double rating, String description, boolean hasDiscount, boolean exclusive) {
            this.name = name;
            this.platform = platform;
            this.price = price;
            this.salePrice = salePrice;
            this.rating = rating;
            this.description = description;
            this.hasDiscount = hasDiscount;
            this.exclusive = exclusive;
        }

        boolean discounted() {
            return hasDiscount && salePrice > 0 && salePrice < price;
        }

        double currentPrice() {
            return discounted() ? salePrice : price;
        }

        String displayPrice() {
            if (discounted()) {
                return String.format("$%.2f  (was $%.2f)", salePrice, price);
            }
            return String.format("$%.2f", price);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PixelPlayApp().setVisible(true));
    }
}
