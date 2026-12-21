package org.apache.sshd.client;

import java.awt.Component;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.management.RuntimeMXBean;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.text.JTextComponent;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.function.FailableFunction;
import org.apache.commons.lang3.function.FailableSupplier;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.sshd.client.future.AuthFuture;
import org.apache.sshd.client.session.ClientSession;
import org.apache.sshd.client.session.ClientSessionCreator;
import org.apache.sshd.client.session.ClientSessionHolder;
import org.apache.sshd.common.SshConstants;
import org.apache.sshd.common.auth.PasswordHolder;
import org.apache.sshd.common.auth.UsernameHolder;
import org.apache.sshd.common.config.keys.loader.KeyPairResourceLoader;
import org.apache.sshd.common.future.VerifiableFuture;
import org.apache.sshd.sftp.client.SftpClientFactory;
import org.d2ab.function.ObjIntFunction;
import org.d2ab.function.ObjIntPredicate;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.net.HostAndPort;
import com.google.common.reflect.Reflection;

import freemarker.cache.StringTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import io.github.toolfactory.narcissus.Narcissus;

class RemoteKeystoreSslCertificateExpiryReportTest {

	private static Class<?> CLASS_ITEM = null;

	private static Method METHOD_GET_CLASS, METHOD_TO_STRING_OBJECT, METHOD_TO_STRING_TABLE_MODEL, METHOD_GET_NAME,
			METHOD_MASK, METHOD_IS_SUCCESS, METHOD_CAST, METHOD_TO_MAP, METHOD_COLLECT, METHOD_IS_REGULAR_FILE,
			METHOD_EXISTS, METHOD_IS_FILE, METHOD_TO_PATH, METHOD_GET_PORT, METHOD_TEST_AND_APPLY4,
			METHOD_TEST_AND_APPLY5, METHOD_EVALUATE, METHOD_CONTAINS_KEY, METHOD_PARSE, METHOD_MAP_STREAM,
			METHOD_MAP_INT_STREAM, METHOD_ADD, METHOD_PROCESS, METHOD_FILTER, METHOD_GET_COMMAND, METHOD_TO_CHAR_ARRAY,
			METHOD_FOR_EACH_ITERABLE, METHOD_FOR_EACH_INT_STREAM, METHOD_GET_ITEMS, METHOD_FORMAT,
			METHOD_SET_TEXT_J_TEXT_COMPONENT, METHOD_SET_TEXT_J_LABEL, METHOD_GET_TEXT, METHOD_ANY_MATCH,
			METHOD_ENDS_WITH, METHOD_FIND, METHOD_MATCHER, METHOD_GROUP, METHOD_IS_ASSIGNABLE_FROM, METHOD_STARTS_WITH,
			METHOD_ADD_ROW, METHOD_REMOVE_ROW, METHOD_CONTAINS_ENTRY, METHOD_IS_STATIC, METHOD_APPEND_CHAR,
			METHOD_APPEND_STRING, METHOD_TEST_AND_GET_AS_BOOLEAN, METHOD_TEST_AND_RUN = null;

	@BeforeClass
	private static void beforeClass() throws Throwable {
		//
		final Class<?> clz = RemoteKeystoreSslCertificateExpiryReport.class;
		//
		(METHOD_GET_CLASS = clz.getDeclaredMethod("getClass", Object.class)).setAccessible(true);
		//
		(METHOD_TO_STRING_OBJECT = clz.getDeclaredMethod("toString", Object.class)).setAccessible(true);
		//
		(METHOD_TO_STRING_TABLE_MODEL = clz.getDeclaredMethod("toString", TableModel.class)).setAccessible(true);
		//
		(METHOD_GET_NAME = clz.getDeclaredMethod("getName", Member.class)).setAccessible(true);
		//
		(METHOD_MASK = clz.getDeclaredMethod("mask", String.class, Character.TYPE)).setAccessible(true);
		//
		(METHOD_IS_SUCCESS = clz.getDeclaredMethod("isSuccess", AuthFuture.class)).setAccessible(true);
		//
		(METHOD_CAST = clz.getDeclaredMethod("cast", Class.class, Object.class)).setAccessible(true);
		//
		(METHOD_TO_MAP = clz.getDeclaredMethod("toMap", String[].class)).setAccessible(true);
		//
		(METHOD_COLLECT = clz.getDeclaredMethod("collect", Stream.class, Collector.class)).setAccessible(true);
		//
		(METHOD_IS_REGULAR_FILE = clz.getDeclaredMethod("isRegularFile", Path.class)).setAccessible(true);
		//
		(METHOD_EXISTS = clz.getDeclaredMethod("exists", File.class)).setAccessible(true);
		//
		(METHOD_IS_FILE = clz.getDeclaredMethod("isFile", File.class)).setAccessible(true);
		//
		(METHOD_TO_PATH = clz.getDeclaredMethod("toPath", File.class)).setAccessible(true);
		//
		(METHOD_GET_PORT = clz.getDeclaredMethod("getPort", HostAndPort.class, Integer.TYPE)).setAccessible(true);
		//
		(METHOD_TEST_AND_APPLY4 = clz.getDeclaredMethod("testAndApply", Predicate.class, Object.class,
				FailableFunction.class, FailableFunction.class)).setAccessible(true);
		//
		(METHOD_TEST_AND_APPLY5 = clz.getDeclaredMethod("testAndApply", ObjIntPredicate.class, Object.class,
				Integer.TYPE, ObjIntFunction.class, ObjIntFunction.class)).setAccessible(true);
		//
		(METHOD_EVALUATE = clz.getDeclaredMethod("evaluate", XPath.class, String.class, Object.class, QName.class))
				.setAccessible(true);
		//
		(METHOD_CONTAINS_KEY = clz.getDeclaredMethod("containsKey", Map.class, Object.class)).setAccessible(true);
		//
		(METHOD_PARSE = clz.getDeclaredMethod("parse", DocumentBuilder.class, File.class)).setAccessible(true);
		//
		(METHOD_MAP_STREAM = clz.getDeclaredMethod("map", Stream.class, Function.class)).setAccessible(true);
		//
		(METHOD_MAP_INT_STREAM = clz.getDeclaredMethod("map", IntStream.class, IntUnaryOperator.class))
				.setAccessible(true);
		//
		(METHOD_ADD = clz.getDeclaredMethod("add", Collection.class, Object.class)).setAccessible(true);
		//
		(METHOD_PROCESS = clz.getDeclaredMethod("process", Template.class, Object.class, Writer.class))
				.setAccessible(true);
		//
		(METHOD_FILTER = clz.getDeclaredMethod("filter", Stream.class, Predicate.class)).setAccessible(true);
		//
		(METHOD_GET_COMMAND = clz.getDeclaredMethod("getCommand",
				CLASS_ITEM = testAndApply(x -> IterableUtils.size(x) == 1,
						collect(filter(Arrays.stream(clz.getDeclaredClasses()),
								x -> Objects.equals(x != null ? x.getSimpleName() : null, "Item")),
								Collectors.toList()),
						x -> IterableUtils.get(x, 0), null)))
				.setAccessible(true);
		//
		(METHOD_TO_CHAR_ARRAY = clz.getDeclaredMethod("toCharArray", String.class)).setAccessible(true);
		//
		(METHOD_FOR_EACH_ITERABLE = clz.getDeclaredMethod("forEach", Iterable.class, Consumer.class))
				.setAccessible(true);
		//
		(METHOD_FOR_EACH_INT_STREAM = clz.getDeclaredMethod("forEach", IntStream.class, IntConsumer.class))
				.setAccessible(true);
		//
		(METHOD_GET_ITEMS = clz.getDeclaredMethod("getItems", NodeList.class, XPath.class, DateFormat.class))
				.setAccessible(true);
		//
		(METHOD_FORMAT = clz.getDeclaredMethod("format", DateFormat.class, Date.class)).setAccessible(true);
		//
		(METHOD_SET_TEXT_J_TEXT_COMPONENT = clz.getDeclaredMethod("setText", JTextComponent.class, String.class))
				.setAccessible(true);
		//
		(METHOD_SET_TEXT_J_LABEL = clz.getDeclaredMethod("setText", JLabel.class, String.class)).setAccessible(true);
		//
		(METHOD_GET_TEXT = clz.getDeclaredMethod("getText", JTextComponent.class)).setAccessible(true);
		//
		(METHOD_ANY_MATCH = clz.getDeclaredMethod("anyMatch", Stream.class, Predicate.class)).setAccessible(true);
		//
		(METHOD_ENDS_WITH = clz.getDeclaredMethod("endsWith", String.class, String.class)).setAccessible(true);
		//
		(METHOD_FIND = clz.getDeclaredMethod("find", Matcher.class)).setAccessible(true);
		//
		(METHOD_MATCHER = clz.getDeclaredMethod("matcher", Pattern.class, CharSequence.class)).setAccessible(true);
		//
		(METHOD_GROUP = clz.getDeclaredMethod("group", MatchResult.class)).setAccessible(true);
		//
		(METHOD_IS_ASSIGNABLE_FROM = clz.getDeclaredMethod("isAssignableFrom", Class.class, Class.class))
				.setAccessible(true);
		//
		(METHOD_STARTS_WITH = clz.getDeclaredMethod("startsWith", String.class, String.class)).setAccessible(true);
		//
		(METHOD_ADD_ROW = clz.getDeclaredMethod("addRow", DefaultTableModel.class, Object[].class)).setAccessible(true);
		//
		(METHOD_REMOVE_ROW = clz.getDeclaredMethod("removeRow", DefaultTableModel.class, Integer.TYPE))
				.setAccessible(true);
		//
		(METHOD_CONTAINS_ENTRY = clz.getDeclaredMethod("containsEntry", Multimap.class, Object.class, Object.class))
				.setAccessible(true);
		//
		(METHOD_IS_STATIC = clz.getDeclaredMethod("isStatic", Member.class)).setAccessible(true);
		//
		(METHOD_APPEND_CHAR = clz.getDeclaredMethod("append", StringBuilder.class, Character.TYPE)).setAccessible(true);
		//
		(METHOD_APPEND_STRING = clz.getDeclaredMethod("append", StringBuilder.class, String.class)).setAccessible(true);
		//
		(METHOD_TEST_AND_GET_AS_BOOLEAN = clz.getDeclaredMethod("testAndGetAsBoolean", Boolean.TYPE,
				BooleanSupplier.class)).setAccessible(true);
		//
		(METHOD_TEST_AND_RUN = clz.getDeclaredMethod("testAndRun", Boolean.TYPE, Runnable.class)).setAccessible(true);
		//
	}

	private static class IH implements InvocationHandler {

		private Boolean test, isSuccess, containsKey, add, putAll, anyMatch, put, containsEntry, getAsBoolean;

		private Integer length, rowCount, columnCount, modifiers;

		private Node item;

		private Object evaluate;

		@Override
		public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
			//
			if (Objects.equals(Void.TYPE, getReturnType(method))) {
				//
				return null;
				//
			} // if
				//
			final String name = getName(method);
			//
			if (proxy instanceof Map) {
				//
				if (contains(Arrays.asList("put", "keySet", "entrySet"), name)) {
					//
					return null;
					//
				} else if (Objects.equals(name, "containsKey")) {
					//
					return containsKey;
					//
				} // if
					//
			} else if (proxy instanceof Member && Objects.equals(name, "getName")) {
				//
				return null;
				//
			} else if (Boolean.logicalOr(proxy instanceof Predicate, proxy instanceof ObjIntPredicate)
					&& Objects.equals(name, "test")) {
				//
				return test;
				//
			} else if (proxy instanceof Entry && contains(Arrays.asList("getKey", "getValue"), name)) {
				//
				return null;
				//
			} else if (Boolean.logicalOr(proxy instanceof FailableFunction, proxy instanceof ObjIntFunction)
					&& Objects.equals(name, "apply")) {
				//
				return null;
				//
			} else if (proxy instanceof Stream) {
				//
				if (contains(Arrays.asList("collect", "mapToInt", "map"), name)) {
					//
					return null;
					//
				} else if (Objects.equals(name, "filter")) {
					//
					return proxy;
					//
				} else if (Objects.equals(name, "anyMatch")) {
					//
					return anyMatch;
					//
				} // if
					//
			} else if (proxy instanceof Collection) {
				//
				if (Objects.equals(name, "stream")) {
					//
					return null;
					//
				} else if (Objects.equals(name, "add")) {
					//
					return add;
					//
				} // if
					//
			} else if (proxy instanceof ClientSession
					&& contains(Arrays.asList("auth", "executeRemoteCommand"), "auth")) {
				//
				return null;
				//
			} else if (proxy instanceof VerifiableFuture && Objects.equals(name, "verify")) {
				//
				return null;
				//
			} else if (proxy instanceof AuthFuture && Objects.equals(name, "isSuccess")) {
				//
				return isSuccess;
				//
			} else if (proxy instanceof SftpClientFactory && Objects.equals(name, "createSftpFileSystem")) {
				//
				return null;
				//
			} else if (proxy instanceof ClientSessionHolder && Objects.equals(name, "getClientSession")) {
				//
				return null;
				//
			} else if (proxy instanceof ClientSessionCreator && Objects.equals(name, "connect")) {
				//
				return null;
				//
			} else if (proxy instanceof Path && Objects.equals(name, "getFileSystem")) {
				//
				return null;
				//
			} else if (proxy instanceof IntStream && Objects.equals(name, "max")) {
				//
				return null;
				//
			} else if (proxy instanceof KeyPairResourceLoader && Objects.equals(name, "loadKeyPairs")) {
				//
				return null;
				//
			} else if (proxy instanceof PasswordHolder && Objects.equals(name, "getPassword")) {
				//
				return null;
				//
			} else if (proxy instanceof UsernameHolder && Objects.equals(name, "getUsername")) {
				//
				return null;
				//
			} else if (proxy instanceof Node && contains(Arrays.asList("getAttributes", "getTextContent"), name)) {
				//
				return null;
				//
			} else if (proxy instanceof XPath && Objects.equals(name, "evaluate")) {
				//
				return evaluate;
				//
			} else if (proxy instanceof NamedNodeMap && Objects.equals(name, "getNamedItem")) {
				//
				return null;
				//
			} else if (proxy instanceof NodeList) {
				//
				if (Objects.equals(name, "getLength")) {
					//
					return length;
					//
				} else if (Objects.equals(name, "item")) {
					//
					return item;
					//
				} // if
					//
			} else if (proxy instanceof FailableSupplier && Objects.equals(name, "get")) {
				//
				return null;
				//
			} else if (proxy instanceof Multimap) {
				//
				if (Objects.equals(name, "put")) {
					//
					return put;
					//
				} else if (Objects.equals(name, "putAll")) {
					//
					return putAll;
					//
				} else if (Objects.equals(name, "containsEntry")) {
					//
					return containsEntry;
					//
				} else if (Objects.equals(name, "entries")) {
					//
					return null;
					//
				} // if
					//
			} else if (proxy instanceof RuntimeMXBean
					&& contains(Arrays.asList("getName", "getInputArguments"), name)) {
				//
				return null;
				//
			} else if (proxy instanceof MatchResult && Objects.equals(name, "group")) {
				//
				return null;
				//
			} else if (proxy instanceof TableModel) {
				//
				if (Objects.equals(name, "getRowCount")) {
					//
					return rowCount;
					//
				} else if (Objects.equals(name, "getColumnCount")) {
					//
					return columnCount;
					//
				} else if (Objects.equals(name, "getValueAt")) {
					//
					return null;
					//
				} // if
					//
			} else if (proxy instanceof Member && Objects.equals(name, "getModifiers")) {
				//
				return modifiers;
				//
			} else if (proxy instanceof IntStream && Objects.equals(name, "map")) {
				//
				return proxy;
				//
			} else if (proxy instanceof BooleanSupplier && Objects.equals(name, "getAsBoolean")) {
				//
				return getAsBoolean;
				//
			} // if
				//
			throw new Throwable(name);
			//
		}

	}

	private RemoteKeystoreSslCertificateExpiryReport instance = null;

	private IH ih = null;

	@BeforeMethod
	private void beforeMethod() throws Throwable {
		//
		instance = cast(RemoteKeystoreSslCertificateExpiryReport.class,
				Narcissus.allocateInstance(RemoteKeystoreSslCertificateExpiryReport.class));
		//
		ih = new IH();
		//
	}

	@Test
	private void testNull() throws Throwable {
		//
		final Method[] ms = RemoteKeystoreSslCertificateExpiryReport.class.getDeclaredMethods();
		//
		Method m = null;
		//
		Object result = null;
		//
		Collection<Object> collection = null;
		//
		String toString = null;
		//
		Class<?>[] parameterTypes = null;
		//
		Class<?> parameterType = null;
		//
		Object[] os = null;
		//
		for (int i = 0; ms != null && i < ms.length; i++) {
			//
			if ((m = ArrayUtils.get(ms, i)) == null || m.isSynthetic()
					|| (parameterTypes = m.getParameterTypes()) == null) {
				//
				continue;
				//
			} // if
				//
			clear(collection = ObjectUtils.getIfNull(collection, ArrayList::new));
			//
			for (int j = 0; j < parameterTypes.length; j++) {
				//
				if (Objects.equals(parameterType = ArrayUtils.get(parameterTypes, j), Character.TYPE)) {
					//
					add(collection, Character.valueOf(' '));
					//
				} else if (Objects.equals(parameterType, Integer.TYPE)) {
					//
					add(collection, Integer.valueOf(1));
					//
				} else if (Objects.equals(parameterType, Boolean.TYPE)) {
					//
					add(collection, Boolean.TRUE);
					//
				} else {
					//
					add(collection, null);
					//
				} // if
					//
			} // for
				//
			if (instance == null) {
				//
				instance = cast(RemoteKeystoreSslCertificateExpiryReport.class,
						Narcissus.allocateInstance(RemoteKeystoreSslCertificateExpiryReport.class));
				//
			} // if
				//
			os = toArray(collection);
			//
			result = isStatic(m) ? Narcissus.invokeStaticMethod(m, os) : Narcissus.invokeMethod(instance, m, os);
			//
			toString = Objects.toString(m);
			//
			if (contains(Arrays.asList(Integer.TYPE, Boolean.TYPE), getReturnType(m))) {
				//
				Assert.assertNotNull(result, toString);
				//
			} else {
				//
				Assert.assertNull(result, toString);
				//
			} // if
				//
		} // for
			//
	}

	@Test
	void testIsStatic() throws Throwable {
		//
		Assert.assertTrue(isStatic(METHOD_IS_STATIC));
		//
	}

	private static boolean isStatic(final Member instance) throws Throwable {
		try {
			final Object obj = invoke(METHOD_IS_STATIC, null, instance);
			if (obj instanceof Boolean) {
				return ((Boolean) obj).booleanValue();
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static Class<?> getReturnType(final Method instance) {
		return instance != null ? instance.getReturnType() : null;
	}

	@Test
	private void testNotNull() throws Throwable {
		//
		final Method[] ms = RemoteKeystoreSslCertificateExpiryReport.class.getDeclaredMethods();
		//
		Method m = null;
		//
		Object result = null;
		//
		Collection<Object> collection = null;
		//
		String toString, name = null;
		//
		Class<?>[] parameterTypes = null;
		//
		Class<?> parameterType = null;
		//
		Object[] os = null;
		//
		for (int i = 0; ms != null && i < ms.length; i++) {
			//
			if ((m = ArrayUtils.get(ms, i)) == null || m.isSynthetic()
					|| (parameterTypes = m.getParameterTypes()) == null) {
				//
				continue;
				//
			} // if
				//
			clear(collection = ObjectUtils.getIfNull(collection, ArrayList::new));
			//
			for (int j = 0; j < parameterTypes.length; j++) {
				//
				if (Objects.equals(parameterType = ArrayUtils.get(parameterTypes, j), Character.TYPE)) {
					//
					add(collection, Character.valueOf(' '));
					//
				} else if (Objects.equals(parameterType, Integer.TYPE)) {
					//
					add(collection, Integer.valueOf(1));
					//
				} else if (Objects.equals(parameterType, Boolean.TYPE)) {
					//
					add(collection, Boolean.TRUE);
					//
				} else if (parameterType != null && parameterType.isInterface()) {
					//
					if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
						//
						final List<Field> fs = FieldUtils.getAllFieldsList(getClass(ih));
						//
						Field f = null;
						//
						for (int k = 0; k < IterableUtils.size(fs); k++) {
							//
							if ((f = IterableUtils.get(fs, k)) == null) {
								//
								continue;
								//
							} // if
								//
							final Class<?> type = f.getType();
							//
							if (Objects.equals(type, Boolean.class)) {
								//
								Narcissus.setField(ih, f, Boolean.TRUE);
								//
							} else if (Objects.equals(type, Integer.class)) {
								//
								Narcissus.setField(ih, f, Integer.valueOf(0));
								//
							} // if
								//
						} // for
							//
					} // if
						//
					add(collection, Reflection.newProxy(parameterType, ih = ObjectUtils.getIfNull(ih, IH::new)));
					//
				} else if (parameterType != null && parameterType.isArray()) {
					//
					add(collection, Array.newInstance(parameterType.getComponentType(), 0));
					//
				} else if (Objects.equals(parameterType, Class.class)) {
					//
					add(collection, Class.class);
					//
				} else if (Objects.equals(parameterType, X509Certificate.class)) {
					//
					add(collection, Narcissus.allocateInstance(Class.forName("sun.security.x509.X509CertImpl")));
					//
				} else if (Objects.equals(parameterType, InputStream.class)) {
					//
					add(collection, Narcissus.allocateInstance(ByteArrayInputStream.class));
					//
				} else if (Objects.equals(parameterType, XPathFactory.class)) {
					//
					add(collection, Narcissus.allocateInstance(getClass(XPathFactory.newInstance())));
					//
				} else if (Objects.equals(parameterType, DocumentBuilder.class)) {
					//
					final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
					//
					add(collection,
							Narcissus.allocateInstance(getClass(dbf != null ? dbf.newDocumentBuilder() : null)));
					//
				} else if (Objects.equals(parameterType, Writer.class)) {
					//
					add(collection, Narcissus.allocateInstance(StringWriter.class));
					//
				} else if (Objects.equals(parameterType, DocumentBuilderFactory.class)) {
					//
					add(collection, Narcissus.allocateInstance(getClass(DocumentBuilderFactory.newInstance())));
					//
				} else if (Objects.equals(parameterType, DateFormat.class)) {
					//
					add(collection, Narcissus.allocateInstance(SimpleDateFormat.class));
					//
				} else if (Objects.equals(parameterType, JTextComponent.class)) {
					//
					add(collection, Narcissus.allocateInstance(JTextField.class));
					//
				} else if (contains(Arrays.asList(AbstractButton.class, Component.class), parameterType)) {
					//
					add(collection, Narcissus.allocateInstance(JButton.class));
					//
				} else if (Objects.equals(parameterType, Toolkit.class)) {
					//
					add(collection, Narcissus.allocateInstance(getClass(Toolkit.getDefaultToolkit())));
					//
				} else {
					//
					add(collection, Narcissus.allocateInstance(parameterType));
					//
				} // if
					//
			} // for
				//
			if (instance == null) {
				//
				instance = cast(RemoteKeystoreSslCertificateExpiryReport.class,
						Narcissus.allocateInstance(RemoteKeystoreSslCertificateExpiryReport.class));
				//
			} // if
				//
			os = toArray(collection);
			//
			result = isStatic(m) ? Narcissus.invokeStaticMethod(m, os) : Narcissus.invokeMethod(instance, m, os);
			//
			toString = Objects.toString(m);
			//
			if (Boolean.logicalAnd(Objects.equals(name = getName(m), "getSystemClipboard"),
					Arrays.equals(parameterTypes, new Class<?>[] { Toolkit.class }))) {
				//
				if (GraphicsEnvironment.isHeadless()) {
					//
					Assert.assertNull(result, toString);
					//
				} else {
					//
					Assert.assertNotNull(result, toString);
					//
				} // if
					//
				continue;
				//
			} // if
				//
			if (contains(Arrays.asList(Integer.TYPE, Boolean.TYPE), getReturnType(m))
					|| Boolean.logicalAnd(contains(Arrays.asList("toString", "getClass"), name),
							Arrays.equals(parameterTypes, new Class<?>[] { Object.class }))
					|| Boolean.logicalAnd(Objects.equals(name, "filter"),
							Arrays.equals(parameterTypes, new Class<?>[] { Stream.class, Predicate.class }))
					|| Boolean.logicalAnd(Objects.equals(name, "getCommand"),
							Arrays.equals(parameterTypes, new Class<?>[] { CLASS_ITEM }))
					|| Boolean.logicalAnd(Objects.equals(name, "toItem"),
							Arrays.equals(parameterTypes, new Class<?>[] { Entry.class }))
					|| Boolean.logicalAnd(
							contains(Arrays.asList("getName", "getSimpleName", "getDeclaredFields"), name),
							Arrays.equals(parameterTypes, new Class<?>[] { Class.class }))
					|| Boolean.logicalAnd(Objects.equals(name, "replace"),
							Arrays.equals(parameterTypes,
									new Class<?>[] { String.class, Character.TYPE, Character.TYPE }))
					|| Boolean.logicalAnd(Objects.equals(name, "append"), or(
							Arrays.equals(parameterTypes, new Class<?>[] { StringBuilder.class, String.class }),
							Arrays.equals(parameterTypes, new Class<?>[] { StringBuilder.class, Character.TYPE }),
							Arrays.equals(parameterTypes, new Class<?>[] { StringBuilder.class, Object.class })))
					|| Boolean.logicalAnd(Objects.equals(name, "map"), Arrays.equals(parameterTypes,
							new Class<?>[] { IntStream.class, IntUnaryOperator.class }))) {
				//
				Assert.assertNotNull(result, toString);
				//
			} else {
				//
				Assert.assertNull(result, toString);
				//
			} // if
				//
		} // for
			//
	}

	private static boolean or(final boolean a, final boolean b, final boolean c) {
		return a || b || c;
	}

	private static Class<?> getClass(final Object instance) throws Throwable {
		try {
			final Object obj = invoke(METHOD_GET_CLASS, null, instance);
			if (obj == null) {
				return null;
			} else if (obj instanceof Class<?>) {
				return (Class<?>) obj;
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	public void testToString() throws Throwable {
		//
		final DefaultTableModel dtm = new DefaultTableModel(new Object[] { "", "" }, 0);
		//
		addRow(dtm, new Object[] { null, null });
		//
		Assert.assertEquals(invoke(METHOD_TO_STRING_TABLE_MODEL, null, dtm), String.join(" ", null, null));
		//
		removeRow(dtm, 0);
		//
		addRow(dtm, new Object[] { null, new Date(0) });
		//
		Assert.assertEquals(invoke(METHOD_TO_STRING_TABLE_MODEL, null, dtm), String.join(" ", null, "1970-01-01"));
		//
	}

	private static void removeRow(final DefaultTableModel instance, final int index) throws Throwable {
		try {
			invoke(METHOD_REMOVE_ROW, null, instance, index);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static String toString(final Object instance) throws Throwable {
		try {
			final Object obj = invoke(METHOD_TO_STRING_OBJECT, null, instance);
			if (obj == null) {
				return null;
			} else if (obj instanceof String) {
				return (String) obj;
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static Object invoke(final Method method, final Object instance, final Object... args)
			throws IllegalAccessException, InvocationTargetException {
		return method != null && method.getDeclaringClass() != null ? method.invoke(instance, args) : null;
	}

	private static String getName(final Member instance) throws Throwable {
		try {
			final Object obj = invoke(METHOD_GET_NAME, null, instance);
			if (obj == null) {
				return null;
			} else if (obj instanceof String) {
				return (String) obj;
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static <E> void add(final Collection<E> instance, final E item) throws Throwable {
		try {
			invoke(METHOD_ADD, null, instance, item);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static void clear(final Collection<?> instance) {
		if (instance != null) {
			instance.clear();
		}
	}

	private static boolean contains(final Collection<?> instance, final Object item) {
		return instance != null && instance.contains(item);
	}

	private static Object[] toArray(final Collection<?> instance) {
		return instance != null ? instance.toArray() : null;
	}

	@Test
	void testMask() throws IllegalAccessException, InvocationTargetException {
		//
		final char character = '*';
		//
		Assert.assertEquals(invoke(METHOD_MASK, null, "1", Character.valueOf(character)),
				new String(new char[] { character }));
		//
		Assert.assertEquals(invoke(METHOD_MASK, null, "12", Character.valueOf(character)),
				StringUtils.repeat(character, 2));
		//
		Assert.assertEquals(invoke(METHOD_MASK, null, "123", Character.valueOf(character)),
				String.format("1%1$s3", character));
		//
	}

	@Test
	void testIsSuccess() throws IllegalAccessException, InvocationTargetException {
		//
		if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
			//
			ih.isSuccess = Boolean.FALSE;
			//
		} // if
			//
		Assert.assertEquals(invoke(METHOD_IS_SUCCESS, null, Reflection.newProxy(AuthFuture.class, ih)),
				ih != null ? ih.isSuccess : null);
		//
	}

	@Test
	void testCast() throws Throwable {
		//
		final Object object = new Object();
		//
		Assert.assertSame(cast(Object.class, object), object);
		//
	}

	private static <T> T cast(final Class<T> clz, final Object instance) throws Throwable {
		try {
			return (T) invoke(METHOD_CAST, null, clz, instance);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	void testToMap() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_TO_MAP, null, (Object) new String[] { "=" }),
				Collections.singletonMap("", ""));
		//
		Assert.assertEquals(invoke(METHOD_TO_MAP, null, (Object) new String[] { "= " }),
				Collections.singletonMap("", " "));
		//
		Assert.assertEquals(invoke(METHOD_TO_MAP, null, (Object) new String[] { " =" }),
				Collections.singletonMap(" ", ""));
		//
		Assert.assertEquals(invoke(METHOD_TO_MAP, null, (Object) new String[] { " = " }),
				Collections.singletonMap(" ", " "));
		//
		Assert.assertEquals(invoke(METHOD_TO_MAP, null, (Object) new String[] { " ==" }),
				Collections.singletonMap(" ", "="));
		//
	}

	@Test
	void testCollect() throws Throwable {
		//
		Assert.assertNull(collect(Reflection.newProxy(Stream.class, ObjectUtils.getIfNull(ih, IH::new)), null));
		//
	}

	private static <T, R, A> R collect(final Stream<T> instance, final Collector<? super T, A, R> collector)
			throws Throwable {
		try {
			return (R) invoke(METHOD_COLLECT, null, instance, collector);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	void testIsRegularFile() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_IS_REGULAR_FILE, null,
				Reflection.newProxy(Path.class, ObjectUtils.getIfNull(ih, IH::new))), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_IS_REGULAR_FILE, null, Paths.get(".")), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_IS_REGULAR_FILE, null, Paths.get("pom.xml")), Boolean.TRUE);
		//
	}

	@Test
	void testExists() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_EXISTS, null, new File("a")), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_EXISTS, null, new File(".")), Boolean.TRUE);
		//
	}

	@Test
	void testIsFile() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_IS_FILE, null, new File(".")), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_IS_FILE, null, new File("pom.xml")), Boolean.TRUE);
		//
	}

	@Test
	void testToPath() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNotNull(invoke(METHOD_TO_PATH, null, new File(".")));
		//
	}

	@Test
	void testGetPort() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_GET_PORT, null, HostAndPort.fromHost("127.0.0.1"),
				Integer.valueOf(SshConstants.DEFAULT_PORT)), Integer.valueOf(SshConstants.DEFAULT_PORT));
		//
	}

	@Test
	void testMain() throws Exception {
		//
		RemoteKeystoreSslCertificateExpiryReport.main(new String[] { "file=pom.xml" });
		//
		RemoteKeystoreSslCertificateExpiryReport.main(new String[] { "gui=true" });
		//
	}

	@Test
	void testTestAndApply() throws IllegalAccessException, InvocationTargetException {
		//
		if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
			//
			ih.test = Boolean.FALSE;
			//
		} // if
			//
		Assert.assertNull(invoke(METHOD_TEST_AND_APPLY5, null, Reflection.newProxy(ObjIntPredicate.class, ih), null,
				Integer.valueOf(0), null, null));
		//
	}

	@Test
	void testEvaluate() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNull(invoke(METHOD_EVALUATE, null,
				Reflection.newProxy(XPath.class, ObjectUtils.getIfNull(ih, IH::new)), null, null, null));
		//
	}

	@Test
	void testContainsKey() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_CONTAINS_KEY, null, Collections.emptyMap(), null), Boolean.FALSE);
		//
	}

	@Test
	void testParse() throws IllegalAccessException, InvocationTargetException, ParserConfigurationException {
		//
		final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		//
		Assert.assertNull(invoke(METHOD_PARSE, null, dbf != null ? dbf.newDocumentBuilder() : null, null));
		//
	}

	@Test
	void testMap() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNull(invoke(METHOD_MAP_STREAM, null, Stream.empty(), null));
		//
		Assert.assertNull(invoke(METHOD_MAP_STREAM, null,
				Reflection.newProxy(Stream.class, ih = ObjectUtils.getIfNull(ih, IH::new)), null));
		//
		Assert.assertNull(invoke(METHOD_MAP_INT_STREAM, null, IntStream.empty(), null));
		//
		final IntStream intStream = Reflection.newProxy(IntStream.class, ih);
		//
		Assert.assertSame(invoke(METHOD_MAP_INT_STREAM, null, intStream, null), intStream);
		//
	}

	@Test
	void testProcess() throws IllegalAccessException, InvocationTargetException, IOException {
		//
		final Configuration configuration = new Configuration(Configuration.getVersion());
		//
		final StringTemplateLoader stl = new StringTemplateLoader();
		//
		stl.putTemplate("", "");
		//
		configuration.setTemplateLoader(stl);
		//
		Assert.assertNull(invoke(METHOD_PROCESS, null, configuration.getTemplate(""), null, new StringWriter()));
		//
	}

	private static <T, R, E extends Throwable> R testAndApply(final Predicate<T> predicate, final T value,
			final FailableFunction<T, R, E> functionTrue, final FailableFunction<T, R, E> functionFalse)
			throws Throwable {
		try {
			return (R) invoke(METHOD_TEST_AND_APPLY4, null, predicate, value, functionTrue, functionFalse);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	private static <T> Stream<T> filter(final Stream<T> instance, final Predicate<? super T> predicate)
			throws Throwable {
		try {
			final Object obj = invoke(METHOD_FILTER, null, instance, predicate);
			if (obj == null) {
				return null;
			} else if (obj instanceof Stream) {
				return (Stream) obj;
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	void testGetCommand() throws IllegalAccessException, InvocationTargetException {
		//
		final Object item = Narcissus.allocateInstance(CLASS_ITEM);
		//
		final String storePass = "storePass";
		//
		if (item != null) {
			//
			FieldUtils.writeDeclaredField(item, "storePass", invoke(METHOD_TO_CHAR_ARRAY, null, storePass), true);
			//
		} // if
			//
		Assert.assertEquals(invoke(METHOD_GET_COMMAND, null, item),
				String.format("keytool -delete -keystore \"null\" -alias \"null\" -storepass \"%1$s\"", storePass));
		//
	}

	@Test
	void testForEach() throws IllegalAccessException, InvocationTargetException {
		//
		final Iterable<?> iterable = Collections.emptySet();
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH_ITERABLE, null, iterable, null));
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH_ITERABLE, null, iterable,
				Reflection.newProxy(Consumer.class, ih = ObjectUtils.getIfNull(ih, IH::new))));
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH_ITERABLE, null, Reflection.newProxy(Iterable.class, ih), null));
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH_INT_STREAM, null, IntStream.empty(), null));
		//
	}

	@Test
	void testGetItems() throws IllegalAccessException, InvocationTargetException {
		//
		if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
			//
			ih.length = Integer.valueOf(1);
			//
		} // if
			//
		final NodeList nodeList = Reflection.newProxy(NodeList.class, ih);
		//
		Assert.assertNull(invoke(METHOD_GET_ITEMS, null, nodeList, null, null));
		//
		if (ih != null) {
			//
			ih.item = Reflection.newProxy(Node.class, ih);
			//
			ih.evaluate = nodeList;
			//
		} // if
			//
		Assert.assertNull(invoke(METHOD_GET_ITEMS, null, nodeList, Reflection.newProxy(XPath.class, ih), null));
		//
	}

	@Test
	void testFormat() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNotNull(
				invoke(METHOD_FORMAT, null, new SimpleDateFormat(), Narcissus.allocateInstance(Date.class)));
		//
	}

	@Test
	void testActionPerformed() throws IllegalAccessException {
		//
		if (instance == null) {
			//
			return;
			//
		} // ifs
			//
			// btnExecute
			//
		final AbstractButton btnExecute = new JButton();
		//
		FieldUtils.writeDeclaredField(instance, "btnExecute", btnExecute, true);
		//
		final ActionEvent actionEvent = new ActionEvent(btnExecute, 0, null);
		//
		instance.actionPerformed(actionEvent);
		//
		FieldUtils.writeDeclaredField(instance, "dtm", new DefaultTableModel(new Object[] {}, 1), true);
		//
		instance.actionPerformed(actionEvent);
		//
		// btnCopy
		//
		final AbstractButton btnCopy = new JButton();
		//
		FieldUtils.writeDeclaredField(instance, "btnCopy", btnCopy, true);
		//
		instance.actionPerformed(new ActionEvent(btnCopy, 0, null));
		//
	}

	@Test
	void testSetText() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNull(invoke(METHOD_SET_TEXT_J_TEXT_COMPONENT, null, new JTextField(), null));
		//
		final JLabel jLabel = new JLabel();
		//
		Assert.assertNull(invoke(METHOD_SET_TEXT_J_LABEL, null, jLabel, null));
		//
		Assert.assertNull(invoke(METHOD_SET_TEXT_J_LABEL, null, jLabel, ""));
		//
		Assert.assertNull(invoke(METHOD_SET_TEXT_J_LABEL, null, jLabel, Narcissus.allocateInstance(String.class)));
		//
	}

	@Test
	void testGetText() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_GET_TEXT, null, new JTextField()), "");
		//
	}

	@Test
	void testAnyMatch() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_ANY_MATCH, null, Stream.of((Object) null), Predicates.alwaysTrue()),
				Boolean.TRUE);
		//
		Assert.assertEquals(invoke(METHOD_ANY_MATCH, null, Stream.empty(), null), Boolean.FALSE);
		//
		if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
			//
			ih.anyMatch = Boolean.FALSE;
			//
		} // if
			//
		Assert.assertEquals(invoke(METHOD_ANY_MATCH, null, Reflection.newProxy(Stream.class, ih), null),
				ih != null ? ih.anyMatch : null);
		//
	}

	@Test
	void testEndsWith() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_ENDS_WITH, null, "", null), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_ENDS_WITH, null, "", ""), Boolean.TRUE);
		//
		Assert.assertEquals(invoke(METHOD_ENDS_WITH, null, "", "a"), Boolean.FALSE);
		//
	}

	@Test
	void testFind() throws Throwable {
		//
		final Pattern p = Pattern.compile("\\d+");
		//
		Assert.assertEquals(invoke(METHOD_FIND, null, matcher(p, "")), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_FIND, null, matcher(p, "1")), Boolean.TRUE);
		//
	}

	@Test
	void testMatcher() throws Throwable {
		//
		Assert.assertNull(matcher(Pattern.compile("\\d+"), null));
		//
		Assert.assertNull(
				matcher(Pattern.compile("\\d+"), cast(CharSequence.class, Narcissus.allocateInstance(String.class))));
		//
	}

	private static Matcher matcher(final Pattern instance, final CharSequence input) throws Throwable {
		try {
			final Object obj = invoke(METHOD_MATCHER, null, instance, input);
			if (obj == null) {
				return null;
			} else if (obj instanceof Matcher) {
				return (Matcher) obj;
			}
			throw new Throwable(toString(getClass(obj)));
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	void testGroup() throws Throwable {
		//
		Assert.assertNull(invoke(METHOD_GROUP, null, matcher(Pattern.compile("\\d+"), "")));
		//
	}

	@Test
	void testIsAssignableFrom() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_IS_ASSIGNABLE_FROM, null, Object.class, null), Boolean.FALSE);
		//
	}

	@Test
	void testStartsWith() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertEquals(invoke(METHOD_STARTS_WITH, null, "", ""), Boolean.TRUE);
		//
		Assert.assertEquals(invoke(METHOD_STARTS_WITH, null, "", "a"), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_STARTS_WITH, null, "", null), Boolean.FALSE);
		//
		Assert.assertEquals(invoke(METHOD_STARTS_WITH, null, "", Narcissus.allocateInstance(String.class)),
				Boolean.FALSE);
		//
	}

	@Test
	void testAddRow() throws Throwable {
		//
		addRow(new DefaultTableModel(), null);
		//
	}

	private static void addRow(final DefaultTableModel instance, final Object[] row) throws Throwable {
		try {
			invoke(METHOD_ADD_ROW, null, instance, row);
		} catch (final InvocationTargetException e) {
			throw e.getTargetException();
		}
	}

	@Test
	void testContainsEntry() throws IllegalAccessException, InvocationTargetException {
		//
		final String key = "key";
		//
		Assert.assertEquals(invoke(METHOD_CONTAINS_ENTRY, null, ImmutableMultimap.of(key, "v"), key, key),
				Boolean.FALSE);
		//
	}

	@Test
	void testAppend() throws IllegalAccessException, InvocationTargetException {
		//
		final StringBuilder sb = new StringBuilder();
		//
		Assert.assertSame(invoke(METHOD_APPEND_STRING, null, sb, Narcissus.allocateInstance(String.class)), sb);
		//
		Assert.assertSame(invoke(METHOD_APPEND_STRING, null, sb, ""), sb);
		//
		Assert.assertSame(invoke(METHOD_APPEND_CHAR, null, sb, Character.valueOf(' ')), sb);
		//
	}

	@Test
	void testTestAndGetAsBoolean() throws IllegalAccessException, InvocationTargetException {
		//
		if ((ih = ObjectUtils.getIfNull(ih, IH::new)) != null) {
			//
			ih.getAsBoolean = Boolean.FALSE;
			//
		} // if
			//
		Assert.assertEquals(invoke(METHOD_TEST_AND_GET_AS_BOOLEAN, null, Boolean.TRUE,
				Reflection.newProxy(BooleanSupplier.class, ih)), ih != null ? ih.getAsBoolean : null);
		//
	}

	@Test
	void testTestAndRun() throws IllegalAccessException, InvocationTargetException {
		//
		Assert.assertNull(invoke(METHOD_TEST_AND_RUN, null, Boolean.FALSE, null));
		//
	}

}