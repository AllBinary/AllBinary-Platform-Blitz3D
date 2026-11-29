; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfile extends Object
; jfield GenericProfile logUtil name vector genericProfileActions
Global GenericProfile__sinit% = 0
Function GenericProfile__clinit%()
    If (GenericProfile__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfile__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GenericProfile__initFields%(this%)
    GenericProfile__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfile__init_1%(this%, p_node%)
    Local l_node%, l_nodeList%, l_index%, jfirst_N71119%, l_profileNode%, l_genericProfileDataWorkerType%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfile__initFields(this)
    jm_setName_1__hS(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfile__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfile__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_ade219425cdcce27), jm_getName_0(this)), jr_str(jls_358d7a5b9f30060b)), jr_strOf(jm_getLength_0(l_nodeList))), this, jr_str(jls_7ce8f415cbdbd467))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71119 = 1
    Repeat
        If (Not jfirst_N71119) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71119 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_profileNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_profileNode), GenericProfileDataWorkerData__sget_NAME()) = 0) Then
            l_genericProfileDataWorkerType = GenericProfileDataWorkerType__s_getInstance_1__hO(l_profileNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(GenericProfile__uget_logUtil(this), jr_concat(jr_str(jls_4497afea7326c573), jm_toString_0(l_genericProfileDataWorkerType)), this, jr_str(jls_7ce8f415cbdbd467))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(GenericProfile__uget_vector(this), l_genericProfileDataWorkerType)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfile__new_1%(p_node%)
    Local this%
    GenericProfile__clinit()
    this = jnew(jcid_GenericProfile, jsize_GenericProfile)
    GenericProfile__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfile__init_b_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfile__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfile__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfile__new_b_1%(p_name%)
    Local this%
    GenericProfile__clinit()
    this = jnew(jcid_GenericProfile, jsize_GenericProfile)
    GenericProfile__init_b_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfile__m_getGenericProfileDataWorkerTypeVector_0%(this%)
    Return GenericProfile__uget_vector(this)
    Return 0
    Return 0
End Function
Function GenericProfile__m_add_1__pO%(this%, p_genericProfileDataWorkerType%)
    Local l_genericProfileDataWorkerType%
    l_genericProfileDataWorkerType = p_genericProfileDataWorkerType
    If (jm_contains_1__hO(GenericProfile__uget_vector(this), l_genericProfileDataWorkerType) = 0) Then
        jm_add_1__hO(GenericProfile__uget_vector(this), l_genericProfileDataWorkerType)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfile__m_remove_1__pO%(this%, p_genericProfileDataWorkerType%)
    Local l_genericProfileDataWorkerType%
    l_genericProfileDataWorkerType = p_genericProfileDataWorkerType
    jm_remove_1__hO(GenericProfile__uget_vector(this), l_genericProfileDataWorkerType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfile__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_size%, l_index%, jfirst_N71978%, l_genericProfileDataWorkerType%
    l_document = p_document
    l_node = ModDomHelper__s_createTextNode_3__hOSS(l_document, GenericProfileData__sget_NAME(), GenericProfile__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(GenericProfile__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71978 = 1
    Repeat
        If (Not jfirst_N71978) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71978 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_genericProfileDataWorkerType = jm_get_1__hI(GenericProfile__uget_vector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_genericProfileDataWorkerType, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function GenericProfile__m_getName_0%(this%)
    Return GenericProfile__uget_name(this)
    Return 0
    Return 0
End Function
Function GenericProfile__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GenericProfile__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GenericProfile__m_getGenericProfileActions_0%(this%)
    Return GenericProfile__uget_genericProfileActions(this)
    Return 0
    Return 0
End Function
Function GenericProfile__m_setGenericProfileActions_1__pO%(this%, p_genericProfileActions%)
    Local l_genericProfileActions%
    l_genericProfileActions = p_genericProfileActions
    GenericProfile__uset_genericProfileActions(this, l_genericProfileActions)
    Return 0
    Return 0
End Function
; jstr jls_358d7a5b9f30060b " Child Nodes: "
; jstr jls_4497afea7326c573 "Adding GenericProfileDataWorkerType: "
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_ade219425cdcce27 "Name: "

