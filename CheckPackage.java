package travel.management.system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.*;

public class CheckPackage extends JFrame {

    static final Color NAVY         = new Color(10,  30,  70);
    static final Color NAVY_LIGHT   = new Color(18,  52, 110);
    static final Color GOLD         = new Color(212, 175,  55);
    static final Color GOLD_LIGHT   = new Color(255, 223, 100);
    static final Color WHITE        = Color.WHITE;
    static final Color TEAL         = new Color(0,  180, 170);
    static final Color MAGENTA      = new Color(190,  30, 110);

    static final Color PURPLE       = new Color(48,  18,  90);
    static final Color PURPLE_MID   = new Color(72,  30, 130);
    static final Color SILVER       = new Color(200, 200, 215);
    static final Color SILVER_LIGHT = new Color(230, 230, 245);
    static final Color ROSE         = new Color(210,  60, 120);
    static final Color VIOLET_BADGE = new Color(120,  60, 200);

    static final Color FOREST       = new Color(18,  68,  40);
    static final Color FOREST_MID   = new Color(28,  95,  58);
    static final Color CREAM        = new Color(255, 248, 220);
    static final Color CREAM_DIM    = new Color(210, 200, 160);
    static final Color ORANGE_BADGE = new Color(210, 100,  20);
    static final Color LIME         = new Color(80,  180,  60);

    CheckPackage() {
        setTitle("Travel Packages");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(400, 150, 900, 620);
        setBackground(NAVY);

        JTabbedPane tab = new JTabbedPane();
        tab.setBackground(NAVY);
        tab.setForeground(GOLD);
        tab.setFont(new Font("Georgia", Font.BOLD, 14));
        tab.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        tab.addTab("✦ Ultra Premium", null, buildUltraPremiumPanel());
        tab.addTab("★ Premium",       null, buildPremiumPanel());
        tab.addTab("● Economy",       null, buildEconomyPanel());

        add(tab);
        setVisible(true);
    }

    private JPanel buildUltraPremiumPanel() {
        JPanel outer = gradientPanel(NAVY, NAVY_LIGHT);
        outer.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        outer.add(buildHeader("Ultra Premium Package", "6 Days & 7 Nights", GOLD, GOLD_LIGHT, GOLD), BorderLayout.NORTH);

        String[] features = {
                "✈  Airport Assistance",
                "🏙  Full 1-Day City Tour",
                "🍽  Daily Buffet Breakfast & Dinner",
                "🍹  Welcome Drinks on Arrival",
                "🏝  3 Islands Tour",
                "🗣  English-Speaking Guide"
        };

        outer.add(buildFeatureCard(features, WHITE, GOLD_LIGHT), BorderLayout.CENTER);
        outer.add(buildFooter("☀  Summer Special", MAGENTA, "₹ 12,000 /-", TEAL), BorderLayout.SOUTH);

        return outer;
    }

    private JPanel buildPremiumPanel() {
        JPanel outer = gradientPanel(PURPLE, PURPLE_MID);
        outer.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        outer.add(buildHeader("Premium Package", "4 Days & 5 Nights", SILVER_LIGHT, SILVER, SILVER), BorderLayout.NORTH);

        String[] features = {
                "✈  Airport Pick-up & Drop",
                "🏙  Half-Day City Tour",
                "🍽  Breakfast Included",
                "🍹  Welcome Drink on Arrival",
                "🏝  2 Islands Tour",
                "🗣  English-Speaking Guide"
        };

        outer.add(buildFeatureCard(features, WHITE, SILVER_LIGHT), BorderLayout.CENTER);
        outer.add(buildFooter("★  Monsoon Offer", ROSE, "₹ 7,500 /-", VIOLET_BADGE), BorderLayout.SOUTH);

        return outer;
    }

    private JPanel buildEconomyPanel() {
        JPanel outer = gradientPanel(FOREST, FOREST_MID);
        outer.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        outer.add(buildHeader("Economy Package", "2 Days & 3 Nights", CREAM, CREAM_DIM, CREAM_DIM), BorderLayout.NORTH);

        String[] features = {
                "🚌  Shared Airport Transfer",
                "🗺  Self-Guided City Map",
                "☕  Breakfast Only",
                "🏖  1 Beach Visit",
                "📷  Photo Spot Stops",
                "📋  Basic Travel Insurance"
        };

        outer.add(buildFeatureCard(features, CREAM, CREAM_DIM), BorderLayout.CENTER);
        outer.add(buildFooter("🌿  Budget Friendly", LIME, "₹ 3,999 /-", ORANGE_BADGE), BorderLayout.SOUTH);

        return outer;
    }

    private JPanel gradientPanel(Color from, Color to) {
        return new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, from, getWidth(), getHeight(), to));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    private JPanel buildHeader(String titleText, String subtitleText,
                               Color titleColor, Color subtitleColor, Color sepColor) {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = makeLabel(titleText, 34, Font.BOLD, titleColor);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));

        JLabel subtitle = makeLabel(subtitleText, 17, Font.ITALIC, subtitleColor);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(subtitle);
        header.add(Box.createVerticalStrut(10));

        JSeparator sep = new JSeparator();
        sep.setForeground(sepColor);
        sep.setBackground(sepColor);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(sep);

        return header;
    }

    private JPanel buildFeatureCard(String[] features, Color evenColor, Color oddColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 18));
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 18, 18));
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        for (int i = 0; i < features.length; i++) {
            JLabel fl = makeLabel(features[i], 18, Font.PLAIN, i % 2 == 0 ? evenColor : oddColor);
            fl.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(fl);
            card.add(Box.createVerticalStrut(6));
        }

        return card;
    }

    private JPanel buildFooter(String offerText, Color offerColor, String priceText, Color badgeColor) {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);

        JLabel bookNow = makeLabel("BOOK NOW", 22, Font.BOLD, WHITE);
        bookNow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel offer = makeLabel(offerText, 18, Font.BOLD, offerColor);
        offer.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(bookNow);
        left.add(Box.createVerticalStrut(6));
        left.add(offer);

        JLabel price = new JLabel(priceText) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(badgeColor);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        price.setFont(new Font("Georgia", Font.BOLD, 24));
        price.setForeground(WHITE);
        price.setOpaque(false);
        price.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        price.setHorizontalAlignment(SwingConstants.CENTER);

        footer.add(left, BorderLayout.WEST);
        footer.add(price, BorderLayout.EAST);

        return footer;
    }

    private JLabel makeLabel(String text, int size, int style, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Georgia", style, size));
        lbl.setForeground(color);
        return lbl;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CheckPackage::new);
    }
}
