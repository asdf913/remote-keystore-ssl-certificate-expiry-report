package org.apache.sshd.client;

import java.awt.Component;
import java.awt.Container;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.EventObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.Properties;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;
import javax.swing.text.JTextComponent;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.EnumerationUtils;
import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.function.FailableConsumer;
import org.apache.commons.lang3.function.FailableFunction;
import org.apache.commons.lang3.function.FailableSupplier;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.stream.Streams.FailableStream;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.apache.sshd.client.future.AuthFuture;
import org.apache.sshd.client.future.ConnectFuture;
import org.apache.sshd.client.keyverifier.AcceptAllServerKeyVerifier;
import org.apache.sshd.client.keyverifier.ServerKeyVerifier;
import org.apache.sshd.client.session.ClientSession;
import org.apache.sshd.client.session.ClientSessionCreator;
import org.apache.sshd.client.session.ClientSessionHolder;
import org.apache.sshd.common.SshConstants;
import org.apache.sshd.common.auth.BasicCredentialsImpl;
import org.apache.sshd.common.auth.BasicCredentialsProvider;
import org.apache.sshd.common.auth.PasswordHolder;
import org.apache.sshd.common.auth.UsernameHolder;
import org.apache.sshd.common.config.keys.FilePasswordProvider;
import org.apache.sshd.common.config.keys.loader.KeyPairResourceLoader;
import org.apache.sshd.common.future.VerifiableFuture;
import org.apache.sshd.common.session.SessionContext;
import org.apache.sshd.putty.PuttyKeyUtils;
import org.apache.sshd.sftp.client.SftpClientFactory;
import org.apache.sshd.sftp.client.fs.SftpFileSystem;
import org.apache.sshd.sftp.client.fs.SftpPath;
import org.d2ab.function.ObjIntFunction;
import org.d2ab.function.ObjIntPredicate;
import org.javatuples.Quartet;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Multimap;
import com.google.common.net.HostAndPort;
import com.sun.jna.platform.win32.Kernel32Util;

import freemarker.cache.ClassTemplateLoader;
import freemarker.ext.beans.BeansWrapper;
import freemarker.template.Configuration;
import freemarker.template.DefaultObjectWrapperBuilder;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateHashModel;
import freemarker.template.Version;
import io.github.toolfactory.narcissus.Narcissus;
import net.miginfocom.swing.MigLayout;

public class RemoteKeystoreSslCertificateExpiryReport extends JPanel implements ActionListener {

	private static final long serialVersionUID = -7623063754610010932L;

	private static final Logger LOG = LoggerFactory.getLogger(RemoteKeystoreSslCertificateExpiryReport.class);

	private static final String VALUE = "value";

	private static final String PRIVATE_KEY = "privateKey";

	private static final String STORE_PASS = "storePass";

	private static final String PASSWORD = "password";

	@Target(ElementType.FIELD)
	@Retention(RetentionPolicy.RUNTIME)
	private @interface Note {
		String value();
	}

	private static class Item {

		private HostAndPort hostAndPort;

		@Note("Path")
		private String path;

		@Note("Name")
		private String name;

		private String command;

		private Date expiryDate;

		private char[] storePass;

	}

	@Note("Host")
	private JTextComponent jtcHost;

	@Note("Port")
	private JTextComponent jtcPort;

	@Note("User")
	private JTextComponent jtcUser;

	@Note("Password")
	private JTextComponent jtcPassword;

	@Note("Path")
	private JTextComponent jtcPath;

	@Note("Store Pass")
	private JTextComponent jtcStorePass;

	private JTextComponent jtcPrivateKey;

	@Note("Private Key")
	private AbstractButton btnPrivateKey;

	@Note("Execute")
	private AbstractButton btnExecute;

	private AbstractButton btnCopy;

	private DefaultTableModel dtm = null;

	public static void main(final String[] args) throws Exception {
		//
		final Map<String, String> map = toMap(args);
		//
		final DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		//
		if (Boolean.logicalOr(isGui(), Objects.equals(MapUtils.getObject(map, "gui"), "true"))) {
			//
			final RemoteKeystoreSslCertificateExpiryReport instance = new RemoteKeystoreSslCertificateExpiryReport();
			//
			instance.setLayout(new MigLayout());
			//
			add(instance, new JLabel("Host"));
			//
			final Properties properties = new Properties();
			//
			final File file = new File(String.join(".", getSimpleName(getClass(instance)), "properties"));
			//
			if (and(exists(file), isFile(file), file.canRead())) {
				//
				try (final InputStream is = new FileInputStream(file)) {
					//
					properties.load(is);
					//
				} // try
					//
			} // if
				//
			final String growx = "growx";
			//
			final String wrap = "wrap";
			//
			instance.add(instance.jtcHost = new JTextField(properties.getProperty("host")),
					String.format("wmin %1$s,%2$s,%3$s", 200, growx, wrap));
			//
			add(instance, new JLabel("Port"));
			//
			instance.add(instance.jtcPort = new JTextField(properties.getProperty("port")),
					String.format("%1$s,%2$s", growx, wrap));
			//
			add(instance, new JLabel("User"));
			//
			instance.add(instance.jtcUser = new JTextField(properties.getProperty("user")),
					String.format("%1$s,%2$s", growx, wrap));
			//
			add(instance, new JLabel("Password"));
			//
			instance.add(instance.jtcPassword = new JPasswordField(properties.getProperty(PASSWORD)),
					String.format("%1$s,%2$s", growx, wrap));
			//
			add(instance, new JLabel("Path"));
			//
			instance.add(instance.jtcPath = new JTextField(properties.getProperty("path")),
					String.format("%1$s,%2$s", growx, wrap));
			//
			add(instance, new JLabel("Store Pass"));
			//
			instance.add(instance.jtcStorePass = new JPasswordField(properties.getProperty(STORE_PASS)),
					String.format("%1$s,%2$s", growx, wrap));
			//
			add(instance, new JLabel("Private Key"));
			//
			instance.add(instance.jtcPrivateKey = new JTextField(properties.getProperty(PRIVATE_KEY)), growx);
			//
			instance.jtcPrivateKey.setEditable(false);
			//
			instance.add(instance.btnPrivateKey = new JButton("Select"), wrap);
			//
			add(instance, new JLabel());
			//
			instance.add(instance.btnExecute = new JButton("Execute"), wrap);
			//
			add(instance, new JLabel());
			//
			final JTable jTable = new JTable(
					instance.dtm = new DefaultTableModel(new Object[] { "Alias", "Not After" }, 0) {
						@Override
						public boolean isCellEditable(final int row, final int column) {
							return false;
						}
					});
			//
			instance.add(new JScrollPane(jTable), wrap);
			//
			final TableCellRenderer tcr = jTable.getDefaultRenderer(Object.class);
			//
			jTable.setDefaultRenderer(Object.class, (table, value, isSelected, hasFocus, row, column) -> {
				//
				final Component component = tcr != null
						? tcr.getTableCellRendererComponent(jTable, value, isSelected, hasFocus, row, column)
						: null;
				//
				if (value instanceof Date) {
					//
					setText(cast(JLabel.class, component), format(df, (Date) value));
					//
				} // if
					//
				return component;
				//
			});
			//
			add(instance, new JLabel());
			//
			add(instance, instance.btnCopy = new JButton("Copy"));
			//
			setEnabled(instance.btnCopy, false);
			//
			new FailableStream<>(
					map(filter(
							testAndApply(Objects::nonNull, getDeclaredFields(getClass(instance)), Arrays::stream, null),
							f -> isAssignableFrom(AbstractButton.class, getType(f))),
							f -> cast(AbstractButton.class,
									testAndApply(Objects::nonNull, f,
											x -> testAndApply(RemoteKeystoreSslCertificateExpiryReport::isStatic, x,
													Narcissus::getStaticField, y -> Narcissus.getField(instance, y)),
											null)))

			).forEach(x -> addActionListener(x, instance));
			//
			final JFrame jFrame = testAndGet(Boolean.logicalAnd(!GraphicsEnvironment.isHeadless(), !isTestMode()),
					JFrame::new);
			//
			setDefaultCloseOperation(jFrame, WindowConstants.EXIT_ON_CLOSE);
			//
			add(jFrame, instance);
			//
			pack(jFrame);
			//
			setVisible(jFrame, true);
			//
			return;
			//
		} // if
			//
		if (containsKey(map, "file")) {
			//
			final File file = testAndApply(Objects::nonNull, MapUtils.getObject(map, "file"), File::new, null);
			//
			info(LOG, "file={}", getAbsolutePath(file));
			//
			final Document document = parse(newDocumentBuilder(DocumentBuilderFactory.newInstance()), file);
			//
			final XPath xp = newXPath(XPathFactory.newInstance());
			//
			final NodeList nodeList = cast(NodeList.class, evaluate(xp, "/*/config", document, XPathConstants.NODESET));
			//
			final Collection<Item> items = getItems(nodeList, xp, df);
			//
			forEach(items, RemoteKeystoreSslCertificateExpiryReport::setCommand);
			//
			final Version version = Configuration.VERSION_2_3_35;
			//
			final Configuration configuration = new Configuration(version);
			//
			configuration
					.setTemplateLoader(new ClassTemplateLoader(RemoteKeystoreSslCertificateExpiryReport.class, "/"));
			//
			try (final Writer writer = testAndGet(!isTestMode(),
					() -> new FileWriter(new File("ReportKeystoreSslCertificateExpiryReport.html")))) {
				//
				final Map<String, Object> temp = new LinkedHashMap<>(Collections.singletonMap("statics",
						getStaticModels(new DefaultObjectWrapperBuilder(version).build())));
				//
				put(temp, "items", items);
				//
				put(temp, "entries",
						collect(map(stream(entries(collect(stream(items), LinkedListMultimap::create, (a, b) -> {
							//
							if (b != null && !containsEntry(a, b.hostAndPort, b.path)) {
								//
								put(a, b.hostAndPort, b.path);
								//
							} // if
								//
						}, RemoteKeystoreSslCertificateExpiryReport::putAll))), x -> {
							//
							final Map<String, Object> m = new LinkedHashMap<>(
									Collections.singletonMap("hostAndPort", getKey(x)));
							//
							final Object value = getValue(x);
							//
							put(m, "path", value);
							//
							put(m, "command", String.format(
									"for f in %1$s;do cp -p $f{,.`date -r $f +%%Y%%m%%d_%%H%%M%%S`};done", value));
							//
							return m;
							//
						}), Collectors.toList()));
				//
				process(configuration.getTemplate("/report.ftl"), temp, writer);
				//
			} // try
				//
		} else {
			//
			final String host = MapUtils.getObject(map, "host");
			//
			final int port = NumberUtils.toInt(MapUtils.getObject(map, "port"), SshConstants.DEFAULT_PORT);
			//
			final String user = MapUtils.getObject(map, "user");
			//
			final String password = MapUtils.getObject(map, PASSWORD);
			//
			final String path = MapUtils.getObject(map, "path");
			//
			final String storePass = MapUtils.getObject(map, STORE_PASS);
			//
			final String privateKey = MapUtils.getObject(map, PRIVATE_KEY);
			//
			info(LOG, "host      ={}", host);
			//
			info(LOG, "port      ={}", port);
			//
			info(LOG, "user      ={}", user);
			//
			info(LOG, "password  ={}", mask(password, '*'));
			//
			info(LOG, "path      ={}", path);
			//
			info(LOG, "storePass ={}", mask(storePass, '*'));
			//
			info(LOG, "privateKey={}", privateKey);
			//
			final Map<String, Date> aliasNotAfterMap = perform(
					testAndApply(Objects::nonNull, host, x -> HostAndPort.fromParts(x, port), null),
					SshConstants.DEFAULT_PORT, new BasicCredentialsImpl(user, password), path,
					testAndApply(Objects::nonNull, privateKey, File::new, null), toCharArray(storePass));
			//
			final int maxLength = orElse(max(mapToInt(stream(keySet(aliasNotAfterMap)), StringUtils::length)), 0);
			//
			forEach(aliasNotAfterMap, (k, v) -> info(LOG, "{} {}", StringUtils.rightPad(k, maxLength), format(df, v)));
			//
		} // if
			//
	}

	private static void setEnabled(final AbstractButton instance, final boolean enabled) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), "appContext")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field != null && Narcissus.getField(instance, field) == null) {
			//
			return;
			//
		} // if
			//
		if ((field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "model")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null)) == null || Narcissus.getField(instance, field) != null) {
			//
			instance.setEnabled(enabled);
			//
		} // if
			//
	}

	private static boolean and(final boolean a, final boolean b, final boolean c) {
		return Boolean.logicalAnd(Boolean.logicalAnd(a, b), c);
	}

	private static void setVisible(final Component instnace, final boolean visible) {
		if (instnace != null) {
			instnace.setVisible(visible);
		}
	}

	private static void pack(final Window instance) {
		//
		if (instance == null || GraphicsEnvironment.isHeadless()) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), "objectLock")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.pack();
			//
		} // if
			//
	}

	private static void add(final Container instance, final Component comp) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), "component")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.add(comp);
			//
		} // if
			//
	}

	private static void setDefaultCloseOperation(final JFrame instance, final int operation) {
		if (instance != null) {
			instance.setDefaultCloseOperation(operation);
		}
	}

	private static boolean isStatic(final Member instance) {
		return instance != null && Modifier.isStatic(instance.getModifiers());
	}

	private static void addActionListener(final AbstractButton instance, final ActionListener actionListener) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "listenerList")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.addActionListener(actionListener);
			//
		} // if
			//
	}

	private static <K, V> void put(final Multimap<K, V> instance, final K key, final V value) {
		if (instance != null) {
			instance.put(key, value);
		}
	}

	private static <K, V> boolean containsEntry(final Multimap<K, V> instance, final K key, final V value) {
		return instance != null && instance.containsEntry(key, value);
	}

	private static String getSimpleName(final Class<?> instance) {
		return instance != null ? instance.getSimpleName() : null;
	}

	private static boolean isAssignableFrom(final Class<?> a, final Class<?> b) {
		return a != null && b != null && a.isAssignableFrom(b);
	}

	private static Field[] getDeclaredFields(final Class<?> instance) {
		return instance != null ? instance.getDeclaredFields() : null;
	}

	private static boolean isGui() {
		//
		final String className = getName(getClass(FileSystems.getDefault()));
		//
		if (Objects.equals(className, "sun.nio.fs.MacOSXFileSystem")) {
			//
			// https://stackoverflow.com/questions/2468059/how-to-detect-that-code-is-running-inside-eclipse-ide
			//
			if (anyMatch(stream(getInputArguments(ManagementFactory.getRuntimeMXBean())),
					x -> startsWith(x, "-agentlib:jdwp"))) {
				//
				return false;
				//
			} // if
				//
			return System.console() == null;
			//
		} // if
			//
		if (Objects.equals(className, "sun.nio.fs.WindowsFileSystem")) {
			//
			final Matcher matcher = matcher(Pattern.compile("\\d+"), getName(ManagementFactory.getRuntimeMXBean()));
			//
			if (find(matcher)) {
				//
				return BooleanUtils.toBooleanDefaultIfNull(testAndApply(NumberUtils::isDigits, group(matcher),
						x -> endsWith(Kernel32Util.QueryFullProcessImageName(NumberUtils.toInt(x), 0), "javaw.exe"),
						null), false);
				//
			} // if
				//
		} // if
			//
		return false;
		//
	}

	private static <T> boolean anyMatch(final Stream<T> instance, final Predicate<? super T> predicate) {
		return instance != null && (Proxy.isProxyClass(getClass(instance)) || predicate != null)
				&& instance.anyMatch(predicate);
	}

	private static boolean startsWith(final String instance, final String prefix) {
		//
		if (instance == null || prefix == null) {
			//
			return false;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return (field == null || Boolean.logicalAnd(Narcissus.getField(instance, field) != null,
				Narcissus.getField(prefix, field) != null)) && instance.startsWith(prefix);
		//
	}

	private static boolean endsWith(final String instance, final String suffix) {
		//
		if (instance == null || suffix == null) {
			//
			return false;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return (field == null || Boolean.logicalAnd(Narcissus.getField(instance, field) != null,
				Narcissus.getField(suffix, field) != null)) && instance.endsWith(suffix);
		//
	}

	private static boolean find(final Matcher instance) {
		//
		if (instance == null) {
			//
			return false;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "groups")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return (field == null || Narcissus.getField(instance, field) != null) && instance.find();
		//
	}

	private static Matcher matcher(final Pattern instance, final CharSequence input) {
		//
		if (instance == null || input == null) {
			//
			return null;
			//
		} // if
			//
		final Field normalizedPattern = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "normalizedPattern")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		final Field value = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(input), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return (normalizedPattern == null || Narcissus.getField(instance, normalizedPattern) != null)
				&& (value == null || Narcissus.getField(input, value) != null) ? instance.matcher(input) : null;
		//
	}

	private static String group(final MatchResult instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field first = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "first")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (Objects.equals(getType(first), Integer.TYPE)) {
			//
			return Narcissus.getIntField(instance, first) >= 0 ? instance.group() : null;
			//
		} // if
			//
		return instance.group();
		//
	}

	private static Class<?> getType(final Field instance) {
		return instance != null ? instance.getType() : null;
	}

	private static List<String> getInputArguments(final RuntimeMXBean instance) {
		return instance != null ? instance.getInputArguments() : null;
	}

	private static String getName(final RuntimeMXBean instance) {
		return instance != null ? instance.getName() : null;
	}

	private static String getName(final Class<?> instance) {
		return instance != null ? instance.getName() : null;
	}

	private static String format(final DateFormat instance, final Date date) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "numberFormat")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.format(date) : null;
		//
	}

	private static <K, V> void putAll(final Multimap<K, V> instance,
			final Multimap<? extends K, ? extends V> multimap) {
		if (instance != null) {
			instance.putAll(multimap);
		}
	}

	private static <K, V> Collection<Entry<K, V>> entries(final Multimap<K, V> instance) {
		return instance != null ? instance.entries() : null;
	}

	private static List<Item> getItems(final NodeList nodeList, final XPath xp, final DateFormat df) throws Exception {
		//
		Node node = null;
		//
		HostAndPort hostAndPort = null;
		//
		NamedNodeMap attributes = null;
		//
		BasicCredentialsProvider basicCredentialsProvider = null;
		//
		File privateKey = null;
		//
		NodeList paths = null;
		//
		String path = null;
		//
		char[] storePass = null;
		//
		Map<String, Date> aliasNotAfterMap = null;
		//
		List<Item> items = null, tempItemList = null;
		//
		Item item;
		//
		for (int i = 0; i < getLength(nodeList); i++) {
			//
			if ((node = item(nodeList, i)) == null) {
				//
				continue;
				//
			} // if
				//
			info(LOG, "host      ={}",
					getHost(hostAndPort = testAndApply((a, b) -> a != null,
							getTextContent(getNamedItem(attributes = getAttributes(node), "host")),
							NumberUtils.toInt(getTextContent(getNamedItem(attributes, "port")),
									SshConstants.DEFAULT_PORT),
							HostAndPort::fromParts,
							(a, b) -> testAndApply(Objects::nonNull, a, HostAndPort::fromHost, null))));
			//
			info(LOG, "port      ={}", getPort(hostAndPort, SshConstants.DEFAULT_PORT));
			//
			info(LOG, "user      ={}",
					getUsername(basicCredentialsProvider = new BasicCredentialsImpl(
							getTextContent(getNamedItem(attributes, "user")),
							getTextContent(getNamedItem(attributes, PASSWORD)))));
			//
			info(LOG, "privateKey={}", privateKey = testAndApply(Objects::nonNull,
					getTextContent(getNamedItem(attributes, PRIVATE_KEY)), File::new, null));
			//
			paths = cast(NodeList.class, evaluate(xp, "*/path", node, XPathConstants.NODESET));
			//
			for (int j = 0; j < getLength(paths); j++) {
				//
				final int maxLength = orElse(
						max(mapToInt(
								stream(keySet(
										aliasNotAfterMap = perform(hostAndPort, SshConstants.DEFAULT_PORT,
												basicCredentialsProvider,
												path = getTextContent(
														getNamedItem(getAttributes(node = item(paths, j)), VALUE)),
												privateKey,
												storePass = toCharArray(getTextContent(
														getNamedItem(getAttributes(node), STORE_PASS)))))),
								StringUtils::length)),
						0);
				//
				forEach(aliasNotAfterMap, (k, v) -> info(LOG, "{} {}", StringUtils.rightPad(k, maxLength),
						ObjectUtils.getIfNull(format(df, v), v)));
				//
				tempItemList = collect(
						map(stream(entrySet(aliasNotAfterMap)), RemoteKeystoreSslCertificateExpiryReport::toItem),
						Collectors.toList());
				//
				for (int k = 0; k < IterableUtils.size(tempItemList); k++) {
					//
					if ((item = IterableUtils.get(tempItemList, k)) == null) {
						//
						continue;
						//
					} // if
						//
					item.hostAndPort = hostAndPort;
					//
					item.path = path;
					//
					item.storePass = storePass;
					//
					add(items = ObjectUtils.getIfNull(items, ArrayList::new), item);
					//
				} // for
					//
			} // for
				//
		} // for
			//
		return items;
		//
	}

	private static void setCommand(final Item instance) {
		//
		if (instance != null) {
			//
			instance.command = getCommand(instance);
			//
		} // if
			//
	}

	private static Item toItem(final Entry<String, Date> instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Item item = new Item();
		//
		item.name = getKey(instance);
		//
		item.expiryDate = getValue(instance);
		//
		return item;
		//
	}

	private static String getAbsolutePath(final File instance) {
		return instance != null && instance.getPath() != null ? instance.getAbsolutePath() : null;
	}

	private static DocumentBuilder newDocumentBuilder(final DocumentBuilderFactory instance)
			throws ParserConfigurationException {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "fSecurityManager")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.newDocumentBuilder() : null;
		//
	}

	private static <T> void forEach(final Iterable<T> instance, final Consumer<T> consumer) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		if (Proxy.isProxyClass(getClass(instance)) || consumer != null) {
			//
			instance.forEach(consumer);
			//
		} // if
			//
	}

	private static String getCommand(final Item instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final char[] storePass = instance.storePass;
		//
		if (storePass != null) {
			//
			return String.format("keytool -delete -keystore \"%1$s\" -alias \"%2$s\" -storepass \"%3$s\"",
					instance.path, instance.name, new String(storePass));
			//
		} // if
			//
		return String.format("keytool -delete -keystore \"%1$s\" -alias \"%2$s\"", instance.path, instance.name);
		//
	}

	private static void process(final Template instance, final Object dataModel, final Writer out)
			throws TemplateException, IOException {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field parent = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(stream(FieldUtils.getAllFieldsList(getClass(instance))),
						f -> Objects.equals(getName(f), "parent")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if ((parent == null || Narcissus.getField(instance, parent) != null) && out != null) {
			//
			instance.process(dataModel, out);
			//
		} // if
			//
	}

	private static <T, E extends Exception> T testAndGet(final boolean condition, final FailableSupplier<T, E> supplier)
			throws E {
		return condition && supplier != null ? supplier.get() : null;
	}

	private static boolean isTestMode() {
		try {
			return Class.forName("org.testng.annotations.Test") != null;
		} catch (final ClassNotFoundException e) {
			return false;
		}
	}

	private static TemplateHashModel getStaticModels(final BeansWrapper instance) {
		return instance != null ? instance.getStaticModels() : null;
	}

	private static <E> void add(final Collection<E> instance, final E item) {
		if (instance != null) {
			instance.add(item);
		}
	}

	private static <T, R> Stream<R> map(final Stream<T> instance, final Function<? super T, ? extends R> mapper) {
		return instance != null && (mapper != null || Proxy.isProxyClass(instance.getClass())) ? instance.map(mapper)
				: null;
	}

	private static <K, V> Set<Entry<K, V>> entrySet(final Map<K, V> instance) {
		return instance != null ? instance.entrySet() : null;
	}

	private static Document parse(final DocumentBuilder instance, final File file) throws SAXException, IOException {
		return instance != null && file != null && file.getPath() != null ? instance.parse(file) : null;
	}

	private static XPath newXPath(final XPathFactory instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "_featureManager")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.newXPath() : null;
		//
	}

	private static Node item(final NodeList instance, final int index) {
		return instance != null ? instance.item(index) : null;
	}

	private static int getLength(final NodeList instance) {
		return instance != null ? instance.getLength() : 0;
	}

	private static boolean containsKey(final Map<?, ?> instance, final Object key) {
		return instance != null && instance.containsKey(key);
	}

	private static <T, R> R testAndApply(final ObjIntPredicate<T> predicate, final T value, final int integer,
			final ObjIntFunction<T, R> functionTrue, final ObjIntFunction<T, R> functionFalse) {
		return predicate != null && predicate.test(value, integer) ? apply(functionTrue, value, integer)
				: apply(functionFalse, value, integer);
	}

	private static <T, U> U apply(final ObjIntFunction<T, U> instance, final T value, final int integer) {
		return instance != null ? instance.apply(value, integer) : null;
	}

	private static String getTextContent(final Node instance) {
		return instance != null ? instance.getTextContent() : null;
	}

	private static Node getNamedItem(final NamedNodeMap instance, final String name) {
		return instance != null ? instance.getNamedItem(name) : null;
	}

	private static NamedNodeMap getAttributes(final Node instance) {
		return instance != null ? instance.getAttributes() : null;
	}

	private static Object evaluate(final XPath instance, final String string, final Object object, final QName qName)
			throws XPathExpressionException {
		return instance != null && object != null ? instance.evaluate(string, object, qName) : null;
	}

	private static Map<String, Date> perform(final HostAndPort hostAndPort, final int defaultPort,
			final BasicCredentialsProvider basicCredentialsProvider, final String path, final File privateKey,
			final char[] storePass) throws Exception {
		//
		Map<String, Date> aliasNotAfterMap = null;
		//
		try (final SshClient sshClient = SshClient.setUpDefaultClient()) {
			//
			setServerKeyVerifier(sshClient, AcceptAllServerKeyVerifier.INSTANCE);
			//
			start(sshClient);
			//
			try (final ClientSession clientSession = getClientSession(verify(testAndApply(Objects::nonNull,
					getHost(hostAndPort), x -> connect(sshClient, getUsername(basicCredentialsProvider), x,
							hasPort(hostAndPort) ? getPort(hostAndPort, defaultPort) : defaultPort),
					null)))) {
				//
				testAndAccept(Objects::nonNull, getPassword(basicCredentialsProvider),
						x -> addPasswordIdentity(clientSession, x));
				//
				testAndAccept(Objects::nonNull,
						testAndApply(x -> IterableUtils.size(x) == 1,
								testAndApply(x -> Boolean.logicalAnd(exists(x), isFile(x)), privateKey,
										x -> loadKeyPairs(PuttyKeyUtils.DEFAULT_INSTANCE, null, toPath(x), null), null),
								x -> new ArrayList<>(x).get(0), null),
						x -> addPublicKeyIdentity(clientSession, x));
				//
				try (final SftpFileSystem sftpFileSystem = isSuccess(verify(auth(clientSession)))
						? createSftpFileSystem(SftpClientFactory.instance(), clientSession)
						: null) {
					//
					final Field field = testAndApply(y -> IterableUtils.size(y) == 1,
							collect(filter(stream(
									testAndApply(Objects::nonNull, getClass(path), FieldUtils::getAllFieldsList, null)),
									f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
							y -> IterableUtils.get(y, 0), null);
					//
					if ((field != null && Narcissus.getField(path, field) == null)
							|| !Boolean.parseBoolean(StringUtils.trim(executeRemoteCommand(clientSession,
									String.format("[ -f '%1$s' ] && echo 'true' || echo 'false'", path))))) {
						//
						info(LOG, "{} is not exist", path);
						//
						return null;
						//
					} // if
						//
					byte[] bs = null;
					//
					SftpPath sftpPath = null;
					//
					try (final InputStream is = testAndApply(Objects::nonNull,
							sftpPath = testAndApply(Objects::nonNull, path,
									x -> sftpFileSystem != null ? sftpFileSystem.getPath(x) : null, null),
							Files::newInputStream, null)) {
						//
						if (!isRegularFile(sftpPath)) {
							//
							info(LOG, "{} is not a regular file", path);
							//
							return null;
							//
						} // if
							//
						bs = testAndApply(Objects::nonNull, is, IOUtils::toByteArray, null);
						//
					} // try
						//
					if (!isValidKeyStore(bs, storePass)) {
						//
						info(LOG, "{} is not a valid keystore", path);
						//
						return null;
						//
					} // if
						//
					try (final InputStream is = testAndApply(Objects::nonNull, bs, ByteArrayInputStream::new, null)) {
						//
						final KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
						//
						if (is != null) {
							//
							load(keyStore, is, storePass);
							//
						} // if
							//
						final Iterable<String> aliases = testAndApply(Objects::nonNull, aliases(keyStore),
								EnumerationUtils::toList, null);
						//
						String alias = null;
						//
						Date notAfter, date = null;
						//
						for (int i = 0; i < IterableUtils.size(aliases); i++) {
							//
							if ((notAfter = getNotAfter(cast(X509Certificate.class,
									getCertificate(keyStore, alias = IterableUtils.get(aliases, i))))) == null
									|| ObjectUtils.compare(notAfter,
											date = ObjectUtils.getIfNull(date, Date::new)) > 0) {
								//
								continue;
								//
							} // if
								//
							put(aliasNotAfterMap = ObjectUtils.getIfNull(aliasNotAfterMap, LinkedHashMap::new), alias,
									notAfter);
							//
						} // for
							//
					} // try
						//
				} // try
					//
			} // try
				//
		} // try
			//
		return aliasNotAfterMap;
		//
	}

	private static boolean hasPort(final HostAndPort instance) {
		return instance != null && instance.hasPort();
	}

	private static int getPort(final HostAndPort instance, final int defaultValue) {
		return instance != null && hasPort(instance) ? instance.getPort() : defaultValue;
	}

	private static void setServerKeyVerifier(final ClientAuthenticationManager instance,
			final ServerKeyVerifier serverKeyVerifier) {
		if (instance != null) {
			instance.setServerKeyVerifier(serverKeyVerifier);
		}
	}

	private static String getHost(final HostAndPort instance) {
		return instance != null ? instance.getHost() : null;
	}

	private static String getUsername(final UsernameHolder instance) {
		return instance != null ? instance.getUsername() : null;
	}

	private static String getPassword(final PasswordHolder instance) {
		return instance != null ? instance.getPassword() : null;
	}

	private static void addPublicKeyIdentity(final ClientAuthenticationManager instance, final KeyPair key) {
		if (instance != null) {
			instance.addPublicKeyIdentity(key);
		}
	}

	private static Collection<KeyPair> loadKeyPairs(final KeyPairResourceLoader instance, final SessionContext session,
			final Path path, final FilePasswordProvider passwordProvider, final OpenOption... options)
			throws IOException, GeneralSecurityException {
		return instance != null ? instance.loadKeyPairs(session, path, passwordProvider, options) : null;
	}

	private static boolean exists(final File instance) {
		return instance != null && instance.getPath() != null && instance.exists();
	}

	private static boolean isFile(final File instance) {
		return instance != null && instance.getPath() != null && instance.isFile();
	}

	private static Path toPath(final File instance) {
		return instance != null && instance.getPath() != null ? instance.toPath() : null;
	}

	private static Enumeration<String> aliases(final KeyStore instance) throws KeyStoreException {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "initialized")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null
				|| (Objects.equals(field.getType(), Boolean.TYPE) && Narcissus.getBooleanField(instance, field))
						? instance.aliases()
						: null;
		//
	}

	private static String executeRemoteCommand(final ClientSession instance, final String command) throws IOException {
		return instance != null ? instance.executeRemoteCommand(command) : null;
	}

	private static <K, V> void forEach(final Map<K, V> instance, final BiConsumer<? super K, ? super V> action) {
		if (instance != null) {
			instance.forEach(action);
		}
	}

	private static int orElse(final OptionalInt instance, final int defaultValue) {
		return instance != null ? instance.orElse(defaultValue) : defaultValue;
	}

	private static OptionalInt max(final IntStream instance) {
		return instance != null ? instance.max() : null;
	}

	private static <T> IntStream mapToInt(final Stream<T> instance, final ToIntFunction<? super T> function) {
		return instance != null ? instance.mapToInt(function) : null;
	}

	private static <K> Set<K> keySet(final Map<K, ?> instance) {
		return instance != null ? instance.keySet() : null;
	}

	private static char[] toCharArray(final String instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(y -> IterableUtils.size(y) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				y -> IterableUtils.get(y, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.toCharArray() : null;
		//
	}

	private static boolean isRegularFile(final Path instance) {
		return instance != null && instance.getFileSystem() != null && Files.isRegularFile(instance);
	}

	private static boolean isValidKeyStore(final byte[] bs, final char[] password) {
		//
		try (final InputStream is = testAndApply(Objects::nonNull, bs, ByteArrayInputStream::new, null)) {
			//
			final KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
			//
			load(keyStore, is, password);
			//
			return true;
			//
		} catch (final Exception e) {
			//
			return false;
			//
		} // try
			//
	}

	private static void load(final KeyStore instance, final InputStream stream, final char[] password)
			throws IOException, NoSuchAlgorithmException, CertificateException {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(y -> IterableUtils.size(y) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "keyStoreSpi")), Collectors.toList()),
				y -> IterableUtils.get(y, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.load(stream, password);
			//
		} // if
			//
	}

	private static ConnectFuture connect(final ClientSessionCreator instance, final String username, final String host,
			final int port) throws IOException {
		return instance != null ? instance.connect(username, host, port) : null;
	}

	private static ClientSession getClientSession(final ClientSessionHolder instnace) {
		return instnace != null ? instnace.getClientSession() : null;
	}

	private static Date getNotAfter(final X509Certificate instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "info")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.getNotAfter() : null;
		//
	}

	private static Certificate getCertificate(final KeyStore instance, final String alias) throws KeyStoreException {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "initialized")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null
				|| (Objects.equals(field.getType(), Boolean.TYPE) && Narcissus.getBooleanField(instance, field))
						? instance.getCertificate(alias)
						: null;
		//
	}

	private static void info(final Logger instance, final String format, final Object... arguments) {
		if (instance != null) {
			instance.info(format, arguments);
		}
	}

	private static void start(final SshClient instance) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "state")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.start();
			//
		} // if
			//
	}

	private static <T> T cast(final Class<T> clz, final Object instance) {
		return clz != null && clz.isInstance(instance) ? clz.cast(instance) : null;
	}

	private static String mask(final String instance, final char mask) {
		//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field != null && instance != null && Narcissus.getField(instance, field) == null) {
			//
			return null;
			//
		} // if
			//
		final StringBuilder sb = testAndApply(Objects::nonNull, instance, StringBuilder::new, null);
		//
		final int length = StringUtils.length(sb);
		//
		if (length == 1) {
			//
			return Character.toString(mask);
			//
		} else if (length == 2) {
			//
			return StringUtils.repeat(mask, length);
			//
		} // if
			//
		for (int i = 1; sb != null && i < length - 1; i++) {
			//
			sb.setCharAt(i, mask);
			//
		} // for
			//
		return toString(sb);
		//
	}

	private static String toString(final Object instance) {
		return instance != null ? instance.toString() : null;
	}

	private static void addPasswordIdentity(final ClientAuthenticationManager instance, final String password) {
		if (instance != null) {
			instance.addPasswordIdentity(password);
		}
	}

	private static <T, E extends Exception> void testAndAccept(final Predicate<T> predicate, final T value,
			final FailableConsumer<T, E> consumer) throws E {
		if (test(predicate, value)) {
			accept(consumer, value);
		}
	}

	private static <T, E extends Exception> void accept(final FailableConsumer<T, E> instance, final T value) throws E {
		if (instance != null) {
			instance.accept(value);
		}
	}

	private static SftpFileSystem createSftpFileSystem(final SftpClientFactory instnace, final ClientSession session)
			throws IOException {
		return instnace != null ? instnace.createSftpFileSystem(session) : null;
	}

	private static boolean isSuccess(final AuthFuture instance) {
		return instance != null && instance.isSuccess();
	}

	private static <T> T verify(final VerifiableFuture<T> instnace) throws IOException {
		return instnace != null ? instnace.verify() : null;
	}

	private static AuthFuture auth(final ClientSession instance) throws IOException {
		return instance != null ? instance.auth() : null;
	}

	private static Map<String, String> toMap(final String... ss) {
		//
		Map<String, String> map = null;
		//
		Entry<String, String> entry = null;
		//
		for (int i = 0; i < length(ss); i++) {
			//
			if ((entry = toEntry(ArrayUtils.get(ss, i))) == null) {
				//
				continue;
				//
			} // if
				//
			put(map = ObjectUtils.getIfNull(map, LinkedHashMap::new), getKey(entry), getValue(entry));
			//
		} // for
			//
		return map;
		//
	}

	private static <K, V> void put(final Map<K, V> instance, final K key, final V value) {
		if (instance != null) {
			instance.put(key, value);
		}
	}

	private static <K> K getKey(final Entry<K, ?> instance) {
		return instance != null ? instance.getKey() : null;
	}

	private static <V> V getValue(final Entry<?, V> instance) {
		return instance != null ? instance.getValue() : null;
	}

	private static int length(final Object[] instance) {
		return instance != null ? instance.length : 0;
	}

	private static Entry<String, String> toEntry(final String string) {
		//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(string), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (string != null && field != null && Narcissus.getField(string, field) == null) {
			//
			return null;
			//
		} // if
			//
		if (Objects.equals(string, "=")) {
			//
			return Pair.of("", "");
			//
		} else if (string != null && string.length() == 2 && string.charAt(0) == '=') {
			//
			return Pair.of("", string.substring(1, string.length()));
			//
		} else if (string != null && string.length() == 2 && string.charAt(string.length() - 1) == '=') {
			//
			return Pair.of(string.substring(0, string.length() - 1), "");
			//
		} else if (string != null && string.indexOf('=') >= 0 && string.indexOf('=') == string.lastIndexOf('=')) {
			//
			return Pair.of(StringUtils.substringBefore(string, '='), StringUtils.substringAfter(string, '='));
			//
		} else if (string != null && string.length() > 2 && string.indexOf('=') != string.lastIndexOf('=')) {
			//
			return Pair.of(StringUtils.substring(string, 0, string.indexOf('=')),
					StringUtils.substring(string, string.indexOf('=') + 1));
			//
		} // if
			//
		return null;
		//
	}

	private static String getName(final Member instance) {
		return instance != null ? instance.getName() : null;
	}

	private static <T, R, A> R collect(final Stream<T> instance, final Collector<? super T, A, R> collector) {
		return instance != null && (collector != null || Proxy.isProxyClass(getClass(instance)))
				? instance.collect(collector)
				: null;
	}

	private static <T, R> R collect(final Stream<T> instance, final Supplier<R> supplier,
			final BiConsumer<R, ? super T> accumulator, final BiConsumer<R, R> combiner) {
		return instance != null ? instance.collect(supplier, accumulator, combiner) : null;
	}

	private static <T> Stream<T> filter(final Stream<T> instance, final Predicate<? super T> predicate) {
		return instance != null ? instance.filter(predicate) : instance;
	}

	private static <T> Stream<T> stream(final Collection<T> instance) {
		return instance != null ? instance.stream() : null;
	}

	private static <T, R, E extends Throwable> R testAndApply(final Predicate<T> predicate, final T value,
			final FailableFunction<T, R, E> functionTrue, final FailableFunction<T, R, E> functionFalse) throws E {
		return test(predicate, value) ? apply(functionTrue, value) : apply(functionFalse, value);
	}

	private static <T> boolean test(final Predicate<T> instance, final T value) {
		return instance != null && instance.test(value);
	}

	private static <T, R, E extends Throwable> R apply(final FailableFunction<T, R, E> instance, final T value)
			throws E {
		return instance != null ? instance.apply(value) : null;
	}

	private static Class<?> getClass(final Object instance) {
		return instance != null ? instance.getClass() : null;
	}

	@Override
	public void actionPerformed(final ActionEvent evt) {
		//
		final Object source = getSource(evt);
		//
		if (Objects.equals(source, btnPrivateKey)) {
			//
			final JFileChooser jfc = new JFileChooser(".");
			//
			testAndRun(!GraphicsEnvironment.isHeadless(),
					() -> setText(jtcPrivateKey,
							testAndGet(
									testAndGetAsBoolean(!isTestMode(),
											() -> jfc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION),
									() -> getAbsolutePath(jfc.getSelectedFile()))));
			//
		} else if (Objects.equals(source, btnExecute)) {
			//
			Map<String, Date> aliasNotAfterMap = null;
			//
			Throwable throwable = null;
			//
			try {
				//
				aliasNotAfterMap = perform(
						testAndApply(Objects::nonNull, getText(jtcHost),
								x -> HostAndPort.fromParts(x,
										NumberUtils.toInt(getText(jtcPort), SshConstants.DEFAULT_PORT)),
								null),
						SshConstants.DEFAULT_PORT, new BasicCredentialsImpl(getText(jtcUser), getText(jtcPassword)),
						getText(jtcPath),
						testAndApply(StringUtils::isNotEmpty, getText(jtcPrivateKey), File::new, null),
						toCharArray(getText(jtcStorePass)));
				//
			} catch (final Exception e) {
				//
				error(LOG, getMessage(throwable = e), e);
				//
			} // try
				//
			setEnabled(btnCopy, throwable == null);
			//
			final int rowCount = getRowCount(dtm);
			//
			forEach(map(IntStream.range(0, rowCount), i -> rowCount - i - 1), i -> removeRow(dtm, i));
			//
			forEach(entrySet(aliasNotAfterMap), x -> {
				//
				addRow(dtm, new Object[] { getKey(x), getValue(x) });
				//
			});
			//
		} else if (Objects.equals(source, btnCopy)) {
			//
			setContents(
					testAndGet(Boolean.logicalAnd(!GraphicsEnvironment.isHeadless(), !isTestMode()),
							() -> getSystemClipboard(Toolkit.getDefaultToolkit())),
					new StringSelection(toString(dtm)), null);
			//
		} // if
			//
	}

	private static String toString(final TableModel tm) {
		//
		int maxLength = 0;
		//
		for (int i = 0; i < getRowCount(tm) && getColumnCount(tm) > 0; i++) {
			//
			maxLength = Math.max(maxLength, StringUtils.length(toString(getValueAt(tm, i, 0))));
			//
		} // for
			//
		StringBuilder sb = null;
		//
		int length = 0;
		//
		Object value = null;
		//
		DateFormat df = null;
		//
		for (int i = 0; i < getRowCount(tm); i++) {
			//
			testAndAccept(StringUtils::isNotEmpty, sb = ObjectUtils.getIfNull(sb, StringBuilder::new),
					x -> append(x, System.lineSeparator()));
			//
			length = StringUtils.length(sb);
			//
			for (int j = 0; j < getColumnCount(tm); j++) {
				//
				value = getValueAt(tm, i, j);
				//
				if (length == StringUtils.length(sb)) {
					//
					append(sb, StringUtils.rightPad(toString(value), maxLength));
					//
				} else {
					//
					append(sb, ' ');
					//
					append(sb,
							value instanceof Date
									? format(df = ObjectUtils.getIfNull(df, () -> new SimpleDateFormat("yyyy-MM-dd")),
											(Date) value)
									: value);
					///
				} // if
					//
			} // for
				//
		} // for
			//
		return toString(sb);
		//
	}

	private static Object getSource(final EventObject instance) {
		return instance != null ? instance.getSource() : null;
	}

	private static void testAndRun(final boolean condition, final Runnable runnable) {
		if (condition && runnable != null) {
			runnable.run();
		}
	}

	private static boolean testAndGetAsBoolean(final boolean condition, final BooleanSupplier booleanSupplier) {
		return condition && booleanSupplier != null && booleanSupplier.getAsBoolean();
	}

	private static void forEach(final IntStream instance, final IntConsumer consumer) {
		if (instance != null && (Proxy.isProxyClass(getClass(instance)) || consumer != null)) {
			instance.forEach(consumer);
		}
	}

	private static IntStream map(final IntStream instance, final IntUnaryOperator mapper) {
		return instance != null && (Proxy.isProxyClass(getClass(instance)) || mapper != null) ? instance.map(mapper)
				: null;
	}

	private static StringBuilder append(final StringBuilder instance, final char c) {
		//
		if (instance == null) {
			//
			return instance;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.append(c) : instance;
		//
	}

	private static StringBuilder append(final StringBuilder instance, final String string) {
		//
		if (instance == null) {
			//
			return instance;
			//
		} // if
			//
		Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(stream(FieldUtils.getAllFieldsList(getClass(instance))),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field != null && Narcissus.getField(instance, field) == null) {
			//
			return instance;
			//
		} // if
			//
		return (field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(string), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null)) == null || Narcissus.getField(string, field) != null
						? instance.append(string)
						: instance;
		//
	}

	private static StringBuilder append(final StringBuilder instance, final Object object) {
		//
		if (instance == null) {
			//
			return instance;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.append(object) : instance;
		//
	}

	private static Clipboard getSystemClipboard(final Toolkit instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final int api = Opcodes.ASM9;
		//
		final List<Entry<Integer, String>> typeInsnList = new ArrayList<>();
		//
		final List<Integer> insnList = new ArrayList<>();
		//
		final List<Quartet<Integer, String, String, String>> methodInsnList = new ArrayList<>();
		//
		final List<Triple<String, String, String>> visitLocalVariableList = new ArrayList<>();
		//
		final MethodVisitor mv = new MethodVisitor(api) {

			@Override
			public void visitInsn(final int opcode) {
				add(insnList, opcode);
			}

			@Override
			public void visitLocalVariable(final String name, final String descriptor, final String signature,
					final Label start, final Label end, final int index) {
				add(visitLocalVariableList, Triple.of(name, descriptor, descriptor));
			}

			@Override
			public void visitMethodInsn(final int opcode, final String owner, final String name,
					final String descriptor, boolean isInterface) {
				add(methodInsnList, Quartet.with(opcode, owner, name, descriptor));
			}

			@Override
			public void visitTypeInsn(final int opcode, final String type) {
				add(typeInsnList, Pair.of(opcode, type));
			}

		};
		//
		final ClassVisitor cv = new ClassVisitor(api) {
			//
			@Override
			public MethodVisitor visitMethod(final int access, final String name, final String descriptor,
					final String signature, final String[] exceptions) {
				//
				return Objects.equals(name, "getSystemClipboard") ? mv
						: super.visitMethod(access, name, descriptor, signature, exceptions);
				//
			}
			//
		};
		//
		final Class<?> clz = getClass(instance);
		//
		try (final InputStream is = getResourceAsStream(clz,
				String.format("/%1$s.class", replace(getName(clz), '.', '/')))) {
			//
			new ClassReader(is).accept(cv, 0);
			//
		} catch (final IOException e) {
			//
			error(LOG, getMessage(e), e);
			//
		} // try
			//
		if (CollectionUtils.isEqualCollection(typeInsnList,
				Collections.singleton(Pair.of(Opcodes.NEW, "java/awt/HeadlessException")))
				&& CollectionUtils.isEqualCollection(insnList, Arrays.asList(Opcodes.DUP, Opcodes.ATHROW))
				&& CollectionUtils.isEqualCollection(methodInsnList,
						Collections.singleton(
								Quartet.with(Opcodes.INVOKESPECIAL, "java/awt/HeadlessException", "<init>", "()V")))
				&& CollectionUtils.isEqualCollection(visitLocalVariableList,
						Collections
								.singleton(Triple.of("this", "Lsun/awt/HeadlessToolkit;", "Lsun/awt/HeadlessToolkit;")))
				&& GraphicsEnvironment.isHeadless()) {
			//
			return null;
			//
		} // if
			//
		return instance.getSystemClipboard();
		//
	}

	private static InputStream getResourceAsStream(final Class<?> clz, final String name) {
		//
		if (clz == null) {
			//
			return null;
			//
		} // if
			//
		final Field value = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(stream(FieldUtils.getAllFieldsList(getClass(name))),
						f -> Objects.equals(getName(f), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return value == null || Narcissus.getField(name, value) != null ? clz.getResourceAsStream(name) : null;
		//
	}

	private static String replace(final String instance, final char target, final char replacement) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						x -> Objects.equals(getName(x), VALUE)), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.replace(target, replacement)
				: instance;
		//
	}

	private static void setContents(final Clipboard instance, final Transferable contents, final ClipboardOwner owner) {
		if (instance != null) {
			instance.setContents(contents, owner);
		}
	}

	private static int getRowCount(final TableModel instance) {
		return instance != null ? instance.getRowCount() : 0;
	}

	private static int getColumnCount(final TableModel instance) {
		return instance != null ? instance.getColumnCount() : 0;
	}

	private static Object getValueAt(final TableModel instance, final int rowIndex, final int columnIndex) {
		return instance != null ? instance.getValueAt(rowIndex, columnIndex) : null;
	}

	private static void removeRow(final DefaultTableModel instance, final int index) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(stream(FieldUtils.getAllFieldsList(getClass(instance))),
						f -> Objects.equals(getName(f), "dataVector")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if ((field == null || Narcissus.getField(instance, field) != null)) {
			//
			instance.removeRow(index);
			//
		} // if
			//
	}

	private static void addRow(final DefaultTableModel instance, final Object[] row) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(stream(FieldUtils.getAllFieldsList(getClass(instance))),
						f -> Objects.equals(getName(f), "dataVector")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if ((field == null || Narcissus.getField(instance, field) != null)) {
			//
			instance.addRow(row);
			//
		} // if
			//
	}

	private static String getMessage(final Throwable instance) {
		return instance != null ? instance.getMessage() : null;
	}

	private static void error(final Logger instance, final String msg, final Throwable t) {
		if (instance != null) {
			instance.error(msg, t);
		}
	}

	private static String getText(final JTextComponent instance) {
		//
		if (instance == null) {
			//
			return null;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "model")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		return field == null || Narcissus.getField(instance, field) != null ? instance.getText() : null;
		//
	}

	private static void setText(final JTextComponent instance, final String text) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		final Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "model")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if (field == null || Narcissus.getField(instance, field) != null) {
			//
			instance.setText(text);
			//
		} // if
			//
	}

	private static void setText(final JLabel instance, final String text) {
		//
		if (instance == null) {
			//
			return;
			//
		} // if
			//
		Field field = testAndApply(x -> IterableUtils.size(x) == 1,
				collect(filter(
						stream(testAndApply(Objects::nonNull, getClass(instance), FieldUtils::getAllFieldsList, null)),
						f -> Objects.equals(getName(f), "objectLock")), Collectors.toList()),
				x -> IterableUtils.get(x, 0), null);
		//
		if ((field == null || Narcissus.getField(instance, field) != null)
				&& (text == null
						|| ((field = testAndApply(x -> IterableUtils.size(x) == 1, collect(
								filter(stream(testAndApply(Objects::nonNull, getClass(text),
										FieldUtils::getAllFieldsList, null)), f -> Objects.equals(getName(f), VALUE)),
								Collectors.toList()), x -> IterableUtils.get(x, 0), null)) == null)
						|| Narcissus.getField(text, field) != null)) {
			//
			instance.setText(text);
			//
		} // if
			//
	}

}