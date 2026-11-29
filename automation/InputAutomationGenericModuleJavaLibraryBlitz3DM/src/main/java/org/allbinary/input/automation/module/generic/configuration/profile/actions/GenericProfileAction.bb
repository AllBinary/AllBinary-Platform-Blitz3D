; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileAction extends Object implements DomNodeInterface
; jfield GenericProfileAction logUtil name genericProfileActionScript genericProfileActionJPanel
Global GenericProfileAction__sinit% = 0
Function GenericProfileAction__clinit%()
    If (GenericProfileAction__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileAction__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GenericProfileAction__initFields%(this%)
    GenericProfileAction__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileAction__init_2%(this%, p_genericProfileActionJPanel%, p_node%)
    Local l_genericProfileActionJPanel%, l_node%, l_actionNameNode%
    l_genericProfileActionJPanel = p_genericProfileActionJPanel
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileAction__initFields(this)
    l_actionNameNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNameNode <> 0) Then
        GenericProfileAction__uset_name(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_actionNameNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_80f0cc70d1d5a3cb)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setGenericProfileActionScript_1__hO(this, GenericProfileActionScript__new_2(GenericProfileAction__uget_genericProfileActionJPanel(this), l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileAction__new_2%(p_genericProfileActionJPanel%, p_node%)
    Local this%
    GenericProfileAction__clinit()
    this = jnew(jcid_GenericProfileAction, jsize_GenericProfileAction)
    GenericProfileAction__init_2(this, p_genericProfileActionJPanel, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileAction__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileAction__initFields(this)
    GenericProfileAction__uset_name(this, l_name)
    jm_setGenericProfileActionScript_1__hO(this, GenericProfileActionScript__new_1(GenericProfileAction__uget_genericProfileActionJPanel(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileAction__new_1%(p_name%)
    Local this%
    GenericProfileAction__clinit()
    this = jnew(jcid_GenericProfileAction, jsize_GenericProfileAction)
    GenericProfileAction__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileAction__m_getName_0%(this%)
    Return GenericProfileAction__uget_name(this)
    Return 0
    Return 0
End Function
Function GenericProfileAction__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GenericProfileAction__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GenericProfileAction__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, GenericProfileActionData__sget_NAME(), GenericProfileAction__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileAction__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function GenericProfileAction__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, GenericProfileActionData__sget_NAME(), jm_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(GenericProfileAction__u_getGenericProfileActionScript_0(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function GenericProfileAction__m_getGenericProfileActionScript_0%(this%)
    Return GenericProfileAction__uget_genericProfileActionScript(this)
    Return 0
    Return 0
End Function
Function GenericProfileAction__m_setGenericProfileActionScript_1__pO%(this%, p_genericProfileActionScript%)
    Local l_genericProfileActionScript%
    l_genericProfileActionScript = p_genericProfileActionScript
    GenericProfileAction__uset_genericProfileActionScript(this, l_genericProfileActionScript)
    Return 0
    Return 0
End Function
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_80f0cc70d1d5a3cb "Profile Action Name Node Null"
; jstr jls_dbbcf098f17cc70c "toHashMap()"

