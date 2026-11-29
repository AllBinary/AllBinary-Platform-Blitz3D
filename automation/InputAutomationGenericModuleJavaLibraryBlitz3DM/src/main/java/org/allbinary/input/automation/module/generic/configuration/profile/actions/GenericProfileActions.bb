; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileActions extends Object implements DomNodeInterface DomDocumentMappingInterface
; jfield GenericProfileActions logUtil commonFileStrings name genericProfileActionsJPanel actionsDefaultListModelHelper hashMap
Global GenericProfileActions__sinit% = 0
Global GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH% = 0
Function GenericProfileActions__sget_DEFAULT_PROFILE_ACTIONS_PATH%()
    GenericProfileActions__clinit()
    Return GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH
    Return 0
End Function
Function GenericProfileActions__sset_DEFAULT_PROFILE_ACTIONS_PATH%(v%)
    GenericProfileActions__clinit()
    GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH = v
    Return v
    Return 0
End Function
Function GenericProfileActions__clinit%()
    If (GenericProfileActions__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__sinit = 1
    Object__clinit()
    GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH = jr_concat(GenericProfiles__sget_DEFAULT_PROFILES_PATH(), jr_str(jls_94c36f04b6856320))
    Return 0
    Return 0
End Function
Function GenericProfileActions__initFields%(this%)
    GenericProfileActions__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__uset_commonFileStrings(this, CommonDataFileStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__init_2%(this%, p_genericProfileActionsJPanel%, p_name%)
    Local l_genericProfileActionsJPanel%, l_name%
    l_genericProfileActionsJPanel = p_genericProfileActionsJPanel
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_genericProfileActionsJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_load_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__new_2%(p_genericProfileActionsJPanel%, p_name%)
    Local this%
    GenericProfileActions__clinit()
    this = jnew(jcid_GenericProfileActions, jsize_GenericProfileActions)
    GenericProfileActions__init_2(this, p_genericProfileActionsJPanel, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActions__init_3%(this%, p_genericProfileActionsJPanel%, p_abPath%, p_name%)
    Local l_genericProfileActionsJPanel%, l_abPath%, l_name%
    l_genericProfileActionsJPanel = p_genericProfileActionsJPanel
    l_abPath = p_abPath
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_genericProfileActionsJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_load_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__new_3%(p_genericProfileActionsJPanel%, p_abPath%, p_name%)
    Local this%
    GenericProfileActions__clinit()
    this = jnew(jcid_GenericProfileActions, jsize_GenericProfileActions)
    GenericProfileActions__init_3(this, p_genericProfileActionsJPanel, p_abPath, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActions__init_b_3%(this%, p_genericProfileActionsJPanel%, p_fileInputStream%, p_name%)
    Local l_genericProfileActionsJPanel%, l_fileInputStream%, l_name%
    l_genericProfileActionsJPanel = p_genericProfileActionsJPanel
    l_fileInputStream = p_fileInputStream
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_genericProfileActionsJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fileInit_1__hO(this, l_fileInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__new_b_3%(p_genericProfileActionsJPanel%, p_fileInputStream%, p_name%)
    Local this%
    GenericProfileActions__clinit()
    this = jnew(jcid_GenericProfileActions, jsize_GenericProfileActions)
    GenericProfileActions__init_b_3(this, p_genericProfileActionsJPanel, p_fileInputStream, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActions__m_init_1__pO%(this%, p_genericProfileActionsJPanel%)
    Local l_genericProfileActionsJPanel%
    l_genericProfileActionsJPanel = p_genericProfileActionsJPanel
    jm_setGenericProfileActionsJPanel_1__hO(this, l_genericProfileActionsJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActions__uset_actionsDefaultListModelHelper(this, DefaultListModelHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHashMap_1__hO(this, HashMap__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_save_0%(this%)
    Local l_idFile%, l_idOutData%
    l_idFile = FileOutputStream__new_1(jr_concat(jr_concat(GenericProfileActions__sget_DEFAULT_PROFILE_ACTIONS_PATH(), GenericProfileActions__u_getName_0(this)), jgetf__XML(GenericProfileActions__uget_commonFileStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idOutData = DataOutputStream__new_1(l_idFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_writeBytes_1__hS(l_idOutData, XmlDocumentHelper__s_toString_1__hO(jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_getFile_1__pS%(this%, p_name%)
    Local l_name%, l_fileName%
    l_name = p_name
    l_fileName = jr_concat(jr_concat(GenericProfileActions__uget_DEFAULT_PROFILE_ACTIONS_PATH(this), l_name), jgetf__XML(GenericProfileActions__uget_commonFileStrings(this)))
    Return File__new_1(l_fileName)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_load_0%(this%)
    Local l_file%, l_idFile%
    l_file = jm_getFile_1__hS(this, GenericProfileActions__u_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_0(l_file) <> 0) Then
        l_idFile = FileInputStream__new_1(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fileInit_1__hO(this, l_idFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GenericProfileActions__uget_logUtil(this), jr_concat(jr_str(jls_64ffd1c38822ec53), jr_strOf(jm_getAbsolutePath_0(l_file))), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_fileInit_1__pO%(this%, p_fileInputStream%)
    Local l_fileInputStream%, l_bytes%, l_length%, l_data%, l_endIndex%, l_document%, l_nameNodeList%
    Local l_index%, jfirst_N74138%, l_node%, l_nodeList%
    l_fileInputStream = p_fileInputStream
    l_bytes = jr_newArray(100000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_length = jm_read_1__hA(l_fileInputStream, l_bytes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_data = jr_newString1(l_bytes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endIndex = String__m_lastIndexOfChar_1(l_data, 62)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(jm_substring_2__hII(l_data, 0, (l_endIndex + 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameNodeList = jm_getElementsByTagName_1__hS(l_document, GenericProfileActionsData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActions__uget_logUtil(this), jr_concat(jr_str(jls_a802e3eaf83faae6), jr_strOf(jm_getLength_0(l_nameNodeList))), this, jr_str(jls_7ce8f415cbdbd467))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74138 = 1
    Repeat
        If (Not jfirst_N74138) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74138 = 0
        If (Not (l_index < jm_getLength_0(l_nameNodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nameNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nodeList = jm_getChildNodes_0(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nodeList <> 0) Then
            jm_initActions_1__hO(this, l_nodeList)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(GenericProfileActionData__sget_NAME(), jr_str(jls_bf125d808e4fa68c))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActions__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_c0789d34ea6e249c), jr_strOfLong(jm_size_0(jm_getHashMap_0(this)))), jr_str(jls_56520db9a51e68c1)), this, jr_str(jls_7ce8f415cbdbd467))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDefaultModelList_0(jm_getDefaultListModelHelper_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_initActions_1__pO%(this%, p_nodeList%)
    Local l_nodeList%, l_index%, jfirst_N74570%, l_actionNode%, l_genericConfigurationProfileAction%
    l_nodeList = p_nodeList
    l_index = 0
    jfirst_N74570 = 1
    Repeat
        If (Not jfirst_N74570) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74570 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_actionNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_actionNode <> 0) Then
            l_genericConfigurationProfileAction = GenericProfileAction__new_2(jm_getGenericProfileActionJPanel_0(jm_getGenericProfileActionsJPanel_0(this)), l_actionNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSO(jm_getHashMap_0(this), jm_getName_0(l_genericConfigurationProfileAction), l_genericConfigurationProfileAction)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(jm_getDefaultListModelHelper_0(this), jm_getName_0(l_genericConfigurationProfileAction))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(GenericProfileActionData__sget_NAME(), jr_str(jls_a7ae6a636856781a))))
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
Function GenericProfileActions__m_getDefaultListModelHelper_0%(this%)
    Return GenericProfileActions__uget_actionsDefaultListModelHelper(this)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_getAction_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return jm_get_1__hS(jm_getHashMap_0(this), l_string)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_add_1__pS%(this%, p_name%)
    Local l_name%, l_genericProfileAction%
    l_name = p_name
    l_genericProfileAction = GenericProfileAction__new_1(l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(jm_getHashMap_0(this), jm_getName_0(l_genericProfileAction), l_genericProfileAction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(jm_getDefaultListModelHelper_0(this), jm_getName_0(l_genericProfileAction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDefaultModelList_0(jm_getDefaultListModelHelper_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_remove_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_remove_1__hS(jm_getHashMap_0(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hS(jm_getDefaultListModelHelper_0(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDefaultModelList_0(jm_getDefaultListModelHelper_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActions__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_set%, l_actionNameArray%, l_size%, l_index%, jfirst_N75904%
    Local l_nextActionName%, l_nextGenericProfileAction%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionsData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(jm_getHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_actionNameArray)
    l_index = 0
    jfirst_N75904 = 1
    Repeat
        If (Not jfirst_N75904) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75904 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextActionName = jr_aget(l_actionNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextGenericProfileAction = jm_getAction_1__hS(this, l_nextActionName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_nextGenericProfileAction, l_document))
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
Function GenericProfileActions__m_toXmlDoc_0%(this%)
    Local l_document%, l_node%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_document, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_getGenericProfileActionsJPanel_0%(this%)
    Return GenericProfileActions__uget_genericProfileActionsJPanel(this)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_setGenericProfileActionsJPanel_1__pO%(this%, p_genericProfileActionsJPanel%)
    Local l_genericProfileActionsJPanel%
    l_genericProfileActionsJPanel = p_genericProfileActionsJPanel
    GenericProfileActions__uset_genericProfileActionsJPanel(this, l_genericProfileActionsJPanel)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_getHashMap_0%(this%)
    Return GenericProfileActions__uget_hashMap(this)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_setHashMap_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    GenericProfileActions__uset_hashMap(this, l_hashMap)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_getName_0%(this%)
    Return GenericProfileActions__uget_name(this)
    Return 0
    Return 0
End Function
Function GenericProfileActions__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GenericProfileActions__uset_name(this, l_name)
    Return 0
    Return 0
End Function
; jstr jls_56520db9a51e68c1 " Configuration Profile Action(s)"
; jstr jls_64ffd1c38822ec53 "No Profile: "
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_94c36f04b6856320 "actions/"
; jstr jls_a7ae6a636856781a " Node Null"
; jstr jls_a802e3eaf83faae6 "Number Of Profiles Specified: "
; jstr jls_bf125d808e4fa68c " Name Node Node Children"
; jstr jls_c0789d34ea6e249c "Loaded: "
; jstr jls_dbbcf098f17cc70c "toHashMap()"

