# remote-keystore-ssl-certificate-expiry-report

## Build
<pre>mvn clean package</pre>

## Run
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=cacerts</pre>

### Sample Output
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =cacerts
storePass=null
debian:baltimore_cybertrust_root.pem            Tue May 13 07:59:00 HKT 2025
debian:security_communication_root_ca.pem       Sat Sep 30 12:20:49 HKT 2023
mvnrepository.com_20260906_20261205             Sat Dec 05 19:22:43 HKT 2026
debian:entrust_root_certification_authority.pem Sat Nov 28 04:53:42 HKT 2026</pre>

## Error

### Invalid Key Store File
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=pom.xml</pre>
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =pom.xml
storePass=null
pom.xml is not a valid keystore</pre>

### Not a regular file
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=.</pre>
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =.
storePass=null
. is not a regular file</pre>
