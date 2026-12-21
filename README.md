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
debian:baltimore_cybertrust_root.pem            2025-05-13
debian:security_communication_root_ca.pem       2023-09-30
mvnrepository.com_20260906_20261205             2026-12-05
debian:entrust_root_certification_authority.pem 2026-11-28</pre>

## Error

### Not exist file
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=a</pre>
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =.
storePass=null
a is not exist</pre>

### Not a regular file
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=.</pre>
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =.
storePass=null
. is not a regular file</pre>

### Invalid Key Store File
<pre>java -jar remote-keystore-ssl-certificate-expiry-report-0.0.1-SNAPSHOT.jar host=127.0.0.1 port=2222 user=user password=password path=pom.xml</pre>
<pre>host     =127.0.0.1
port     =2222
user     =user
password =p******d
path     =pom.xml
storePass=null
pom.xml is not a valid keystore</pre>


## Reference
<a href="https://www.ag-grid.com">AG Grid: High-Performance React Grid, Angular Grid, JavaScript Grid</a><br/>
<a href="https://knadh.github.io/tinytabs">tinytabs - a super tiny Javascript plugin for rendering tabs. No dependencies.</a>
