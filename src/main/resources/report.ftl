<html lang="en">
    <head>
        <script src="https://cdn.jsdelivr.net/npm/ag-grid-community/dist/ag-grid-community.min.js"></script>
        <script>
		const initialRowData=[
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
		];

    	const columnDefs=[
			{field:"host",headerName:"Host",enableFilterHandlers:true,maxWidth:125}
		   ,{field:"port",headerName:"Port",enableFilterHandlers:true,maxWidth:83}
		   ,{field:"path",headerName:"Path",enableFilterHandlers:true,maxWidth:344}
		   ,{field:"name",headerName:"Name",enableFilterHandlers:true}
		   ,{field:"nameEndsWithJDK",headerName:"Name ends with JDK",maxWidth:188}
		   ,{field:"expiryDate",headerName:"expiryDate",enableFilterHandlers:true,maxWidth:126}
		   ,{field:"command",headerName:"Command",editable:true}
    	];

		const gridOptions={
     		rowData:initialRowData
      	   ,columnDefs:columnDefs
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
		};

        let gridApi;
		document.addEventListener("DOMContentLoaded",()=>{
      		gridApi=agGrid.createGrid(document.querySelector("#myGrid"),gridOptions);
		});
        </script>
    </head>
    <body style="margin:0px"><div id="myGrid"/></body>
</html>