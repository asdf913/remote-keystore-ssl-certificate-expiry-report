<html lang="en">
	<head>
		<script src="https://cdn.jsdelivr.net/npm/ag-grid-community/dist/ag-grid-community.min.js"></script>
		<link rel="stylesheet" type="text/css" href="https://knadh.github.io/tinytabs/tinytabs.css"/>
		<script>
		<#--//let gridApi;-->
		if(typeof document==="object" && document!==null && typeof document.addEventListener==="function"){
			document.addEventListener("DOMContentLoaded",()=>{
	      		<#--//gridApi=-->
	      		if(typeof agGrid==="object" && agGrid!==null && typeof agGrid.createGrid==="function"){
		      		<#--Remove-->
		      		agGrid.createGrid(document.querySelector("#gridRemove"),{
			     		rowData:[
						<#if items??>
					    	<#list items as item>
					    		<#if item??>
								{
									host:"<#if statics?? && statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"hostAndPort",true)??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"hostAndPort",true).host}</#if>"
									,port:<#if statics?? && statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"hostAndPort",true)??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"hostAndPort",true).port?c}<#else>null</#if>
									,path:"<#if statics??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"path",true)!""}</#if>"
									,name:"<#if statics??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"name",true)!""}</#if>"
									,nameEndsWithJDK:<#if statics?? && statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"name",true)??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"name",true)?ends_with("[jdk]")?string}<#else>null</#if>
									,expiryDate:new Date(<#if statics?? && statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"expiryDate",true)??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"expiryDate",true)?long?c}</#if>)
									,command:"<#if statics?? && statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"command",true)??>${statics["org.apache.commons.lang3.reflect.FieldUtils"].readField(item,"command",true)?json_string}</#if>"}
					    		<#if item?has_next>,</#if>
					    		</#if>
							</#list>
						</#if>
						]
			      	   ,columnDefs:[
							{field:"host",headerName:"Host",enableFilterHandlers:true,maxWidth:125}
						   ,{field:"port",headerName:"Port",enableFilterHandlers:true,maxWidth:83}
						   ,{field:"path",headerName:"Path",enableFilterHandlers:true,maxWidth:344}
						   ,{field:"name",headerName:"Name",enableFilterHandlers:true}
						   ,{field:"nameEndsWithJDK",headerName:"Name ends with JDK",maxWidth:188}
						   ,{field:"expiryDate",headerName:"expiryDate",enableFilterHandlers:true,maxWidth:126}
						   ,{field:"command",headerName:"Command",editable:true}
				    	]
					   ,defaultColDef:{
							flex:1
						   ,sortable:true
						   ,filter:true
						   ,editable:false
						   ,resizable:true
			      		}
					   ,pagination:true
					   ,paginationPageSize:5
					   ,paginationPageSizeSelector:[5,10,20]
					   ,domLayout:"autoHeight"
					});
		      		<#--Backup-->
		      		agGrid.createGrid(document.querySelector("#gridBackup"),{
			     		rowData:[
							<#if entries??>
					    		<#list entries as entry>
						    		<#if entry??>
									{
										host:"<#if entry.hostAndPort??>${entry.hostAndPort.host}</#if>"
										,port:<#if entry.hostAndPort??>${entry.hostAndPort.port?c}</#if>
										,path:"${entry.path!""}"
										,command:"${entry.command!""}"}
						    		<#if entry?has_next>,</#if>
						    		</#if>
					    		</#list>
							</#if>
				    	]
			      	   ,columnDefs:[
							{field:"host",headerName:"Host",enableFilterHandlers:true,maxWidth:125}
						   ,{field:"port",headerName:"Port",enableFilterHandlers:true,maxWidth:83}
						   ,{field:"path",headerName:"Path",enableFilterHandlers:true,maxWidth:344}
						   ,{field:"command",headerName:"Command",editable:true}
						]
					   ,defaultColDef:{
							flex:1
						   ,sortable:true
						   ,filter:true
						   ,editable:false
						   ,resizable:true
			      		}
					   ,pagination:true
					   ,paginationPageSize:5
					   ,paginationPageSizeSelector:[5,10,20]
					   ,domLayout:"autoHeight"
					});
				}<#--if-->
			});
		}<#--if-->
        </script>
		<script type="module">
		import tinytabs from "https://knadh.github.io/tinytabs/tinytabs.js";
		if(typeof tinytabs==="function"){
			tinytabs(document.querySelector("#mytabs"),{});
		}
		</script>
	</head>
	<body style="margin:0px">
		<div id="mytabs">
			<section class="tab-section" id="remove" data-name="Remove" data-default>
				<div id="gridRemove"/>
			</section>
			<section class="tab-section" id="backup" data-name="Backup">
				<div id="gridBackup"/>
			</section>
		</div>
    </body>
</html>