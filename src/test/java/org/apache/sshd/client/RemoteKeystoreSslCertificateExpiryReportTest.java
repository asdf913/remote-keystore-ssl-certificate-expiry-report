package org.apache.sshd.client;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.io.Writer;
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
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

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

import com.google.common.collect.Multimap;
import com.google.common.net.HostAndPort;
import com.google.common.reflect.Reflection;

import freemarker.cache.StringTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import io.github.toolfactory.narcissus.Narcissus;

class RemoteKeystoreSslCertificateExpiryReportTest {

	private static Class<?> CLASS_ITEM = null;

	private static Method METHOD_GET_CLASS, METHOD_TO_STRING, METHOD_GET_NAME, METHOD_MASK, METHOD_IS_SUCCESS,
			METHOD_CAST, METHOD_TO_MAP, METHOD_COLLECT, METHOD_IS_REGULAR_FILE, METHOD_EXISTS, METHOD_IS_FILE,
			METHOD_TO_PATH, METHOD_GET_PORT, METHOD_TEST_AND_APPLY4, METHOD_TEST_AND_APPLY5, METHOD_EVALUATE,
			METHOD_CONTAINS_KEY, METHOD_PARSE, METHOD_MAP, METHOD_ADD, METHOD_PROCESS, METHOD_FILTER,
			METHOD_GET_COMMAND, METHOD_TO_CHAR_ARRAY, METHOD_FOR_EACH, METHOD_GET_ITEMS, METHOD_FORMAT = null;

	@BeforeClass
	private static void beforeClass() throws Throwable {
		//
		final Class<?> clz = RemoteKeystoreSslCertificateExpiryReport.class;
		//
		(METHOD_GET_CLASS = clz.getDeclaredMethod("getClass", Object.class)).setAccessible(true);
		//
		(METHOD_TO_STRING = clz.getDeclaredMethod("toString", Object.class)).setAccessible(true);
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
		(METHOD_MAP = clz.getDeclaredMethod("map", Stream.class, Function.class)).setAccessible(true);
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
		(METHOD_FOR_EACH = clz.getDeclaredMethod("forEach", Iterable.class, Consumer.class)).setAccessible(true);
		//
		(METHOD_GET_ITEMS = clz.getDeclaredMethod("getItems", NodeList.class, XPath.class, DateFormat.class))
				.setAccessible(true);
		//
		(METHOD_FORMAT = clz.getDeclaredMethod("format", DateFormat.class, Date.class)).setAccessible(true);
		//
	}

	private static class IH implements InvocationHandler {

		private Boolean test, isSuccess, containsKey, add, putAll;

		private Integer length;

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
				if (Objects.equals(name, "putAll")) {
					//
					return putAll;
					//
				} else if (Objects.equals(name, "entries")) {
					//
					return null;
					//
				} // if
					//
			} // if
				//
			throw new Throwable(name);
			//
		}

	}

	private IH ih = null;

	@BeforeMethod
	private void beforeMethod() {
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
			result = Narcissus.invokeStaticMethod(m, toArray(collection));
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
				} else {
					//
					add(collection, Narcissus.allocateInstance(parameterType));
					//
				} // if
					//
			} // for
				//
			result = Narcissus.invokeStaticMethod(m, toArray(collection));
			//
			toString = Objects.toString(m);
			//
			if (contains(Arrays.asList(Integer.TYPE, Boolean.TYPE), getReturnType(m))
					|| Boolean.logicalAnd(contains(Arrays.asList("toString", "getClass"), name = getName(m)),
							Arrays.equals(parameterTypes, new Class<?>[] { Object.class }))
					|| Boolean.logicalAnd(Objects.equals(name, "filter"),
							Arrays.equals(parameterTypes, new Class<?>[] { Stream.class, Predicate.class }))
					|| Boolean.logicalAnd(Objects.equals(name, "getCommand"),
							Arrays.equals(parameterTypes, new Class<?>[] { CLASS_ITEM }))
					|| Boolean.logicalAnd(Objects.equals(name, "toItem"),
							Arrays.equals(parameterTypes, new Class<?>[] { Entry.class }))) {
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

	private static String toString(final Object instance) throws Throwable {
		try {
			final Object obj = invoke(METHOD_TO_STRING, null, instance);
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
	void testCast() throws IllegalAccessException, InvocationTargetException {
		//
		final Object object = new Object();
		//
		Assert.assertSame(invoke(METHOD_CAST, null, Object.class, object), object);
		//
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
		Assert.assertNull(invoke(METHOD_MAP, null, Stream.empty(), null));
		//
		Assert.assertNull(
				invoke(METHOD_MAP, null, Reflection.newProxy(Stream.class, ObjectUtils.getIfNull(ih, IH::new)), null));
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
		Assert.assertNull(invoke(METHOD_FOR_EACH, null, iterable, null));
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH, null, iterable,
				Reflection.newProxy(Consumer.class, ih = ObjectUtils.getIfNull(ih, IH::new))));
		//
		Assert.assertNull(invoke(METHOD_FOR_EACH, null, Reflection.newProxy(Iterable.class, ih), null));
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

}