<html>
	<head>
	  <meta http-equiv="Pragma" content="no-cache">
	  <meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>
	  <meta http-equiv="Expires" content="-1">
	  <link rel="stylesheet" TYPE="text/css" href="/WmRoot/webMethods.css">
	  <script src="/WmRoot/webMethods.js.txt"></script>
	  <script src="/WmRoot/menu.js.txt"></script>
	   <script src="/WmRoot/common-menu.js"></script>
	<script type="text/javascript">
	var selected = null;
	var menuInit = false;

	function menuSelect(object, id) {
	  selected = menuext.select(object, id, selected);
	}

	function menuMouseOver(object, id) {
	  menuext.mouseOver(object, id, selected);
	}

	function menuMouseOut(object, id) {
	  menuext.mouseOut(object, id, selected);
	}

	function initMenu(firstImage) {
		menuInit = true;
		return true;
	}
	</script>
	</head>
		

	 <body class="menu" onload="initMenu('%value buttonUrls[0]/url encode(javascript)%')">
	   <table class="menuTable" width="100%" cellspacing="0" cellpadding="0" border="0">
      %scope param(expanded='true') param(text='Code-Sources')%
        %include ../../WmRoot/pub/menu-section.dsp%
		 %include ../../WmRoot/pub/menu-subelement-bottom.dsp%      
      %endscope%

      %scope param(section='Code-Sources') param(text='View') param(url='view-code-sources.dsp')%
        %include ../../WmRoot/pub/menu-subelement.dsp%
      %endscope%
	  
	  %scope param(section='Code-Sources') param(text='Import') param(url='import-code-sources.dsp')%
        %include ../../WmRoot/pub/menu-subelement.dsp%
      %endscope%
	  
	   %scope param(section='Code-Sources') param(text='About') param(url='about.dsp')%
        %include ../../WmRoot/pub/menu-subelement.dsp%
      %endscope%
    </table> 
<script>menuSelect('', 'view-code-sources.dsp')</script>
  </body> 	
</html>
