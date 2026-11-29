; jpackage org.allbinary.logic.visual.theme
; jclass ThemePropertiesView extends Object implements DomNodeInterface
; jfield ThemePropertiesView themeInterface
Global ThemePropertiesView__sinit% = 0
Function ThemePropertiesView__clinit%()
    If (ThemePropertiesView__sinit <> 0) Then
        Return 0
    EndIf
    ThemePropertiesView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ThemePropertiesView__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThemePropertiesView__init_1%(this%, p_themeInterface%)
    Local l_themeInterface%
    l_themeInterface = p_themeInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemePropertiesView__initFields(this)
    ThemePropertiesView__uset_themeInterface(this, l_themeInterface)
    Return 0
    Return 0
End Function
Function ThemePropertiesView__new_1%(p_themeInterface%)
    Local this%
    ThemePropertiesView__clinit()
    this = jnew(jcid_ThemePropertiesView, jsize_ThemePropertiesView)
    ThemePropertiesView__init_1(this, p_themeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemePropertiesView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSU(l_document, jgetf_NAME(ThemeData__s_getInstance_0()), jm_toHashMap_0(ThemePropertiesView__uget_themeInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

