; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfiles extends Object implements DomNodeInterface DomDocumentMappingInterface
; jfield GenericProfiles logUtil hashMap profilesDefaultListModelHelper fileName
Global GenericProfiles__sinit% = 0
Global GenericProfiles__sv_DEFAULT_PROFILES_PATH% = 0
Function GenericProfiles__sget_DEFAULT_PROFILES_PATH%()
    GenericProfiles__clinit()
    Return GenericProfiles__sv_DEFAULT_PROFILES_PATH
    Return 0
End Function
Function GenericProfiles__sset_DEFAULT_PROFILES_PATH%(v%)
    GenericProfiles__clinit()
    GenericProfiles__sv_DEFAULT_PROFILES_PATH = v
    Return v
    Return 0
End Function
Global GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH% = 0
Function GenericProfiles__sget_DEFAULT_PROFILE_ACTIONS_PATH%()
    GenericProfiles__clinit()
    Return GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH
    Return 0
End Function
Function GenericProfiles__sset_DEFAULT_PROFILE_ACTIONS_PATH%(v%)
    GenericProfiles__clinit()
    GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH = v
    Return v
    Return 0
End Function
Global GenericProfiles__sv_DEFAULT_FILE% = 0
Function GenericProfiles__sget_DEFAULT_FILE%()
    GenericProfiles__clinit()
    Return GenericProfiles__sv_DEFAULT_FILE
    Return 0
End Function
Function GenericProfiles__sset_DEFAULT_FILE%(v%)
    GenericProfiles__clinit()
    GenericProfiles__sv_DEFAULT_FILE = v
    Return v
    Return 0
End Function
Function GenericProfiles__clinit%()
    If (GenericProfiles__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfiles__sinit = 1
    Object__clinit()
    GenericProfiles__sv_DEFAULT_PROFILES_PATH = jr_str(jls_b11387e945d3cf9d)
    GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH = jr_concat(GenericProfiles__sget_DEFAULT_PROFILES_PATH(), jr_str(jls_94c36f04b6856320))
    GenericProfiles__sv_DEFAULT_FILE = jr_concat(GenericProfiles__sget_DEFAULT_PROFILES_PATH(), jr_str(jls_88893ce45a117ecb))
    Return 0
    Return 0
End Function
Function GenericProfiles__initFields%(this%)
    GenericProfiles__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfiles__init_1%(this%, p_fileName%)
    Local l_fileName%, l_bytes%, l_idFile%, l_length%, l_data%, l_endIndex%, l_document%, l_nodeList%
    l_fileName = p_fileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfiles__initFields(this)
    GenericProfiles__uset_fileName(this, l_fileName)
    GenericProfiles__uset_profilesDefaultListModelHelper(this, DefaultListModelHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfiles__uset_hashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_0(File__new_1(l_fileName)) <> 0) Then
        l_bytes = jr_newArray(100000)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_idFile = FileInputStream__new_1(l_fileName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_length = jm_read_1__hA(l_idFile, l_bytes)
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
        l_nodeList = jm_getElementsByTagName_1__hS(l_document, GenericProfilesData__sget_NAME())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GenericProfiles__uget_logUtil(this), jr_concat(jr_str(jls_a802e3eaf83faae6), jr_strOf(jm_getLength_0(l_nodeList))), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_nodeList <> 0) Then
            jm_initProfiles_1__hU(this, jm_item_1__hI(l_nodeList, 0))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(GenericProfileActionData__sget_NAME(), jr_str(jls_bf125d808e4fa68c))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_putF_3__hSOS(GenericProfiles__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_c0789d34ea6e249c), jr_strOfLong(jm_size_0(GenericProfiles__uget_hashMap(this)))), jr_str(jls_c06284bcfc2ef7da)), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GenericProfiles__uget_logUtil(this), jr_concat(jr_str(jls_28f369bad981d954), l_fileName), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initDefaultModelList_0(jm_getDefaultListModelHelper_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfiles__new_1%(p_fileName%)
    Local this%
    GenericProfiles__clinit()
    this = jnew(jcid_GenericProfiles, jsize_GenericProfiles)
    GenericProfiles__init_1(this, p_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfiles__m_initProfiles_1__pO%(this%, p_node%)
    Local l_node%, l_nodeList%, l_index%, jfirst_N71762%, l_profileNameNode%, l_genericProfile%
    l_node = p_node
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71762 = 1
    Repeat
        If (Not jfirst_N71762) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71762 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_profileNameNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_profileNameNode), GenericProfileData__sget_NAME()) = 0) Then
            l_genericProfile = GenericProfile__new_1(l_profileNameNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSO(GenericProfiles__uget_hashMap(this), jm_getName_0(l_genericProfile), l_genericProfile)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(jm_getDefaultListModelHelper_0(this), jm_getName_0(l_genericProfile))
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
Function GenericProfiles__m_getDefaultListModelHelper_0%(this%)
    Return GenericProfiles__uget_profilesDefaultListModelHelper(this)
    Return 0
    Return 0
End Function
Function GenericProfiles__m_get_1__pS%(this%, p_name%)
    Local l_name%, l_genericProfile%, l_commonStrings%
    l_name = p_name
    l_genericProfile = jm_get_1__hS(GenericProfiles__uget_hashMap(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_genericProfile = 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GenericProfiles__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_56c1d47a444a4957), l_name), jr_str(jls_754db95bc85262f0)), jr_strOf(GenericProfiles__uget_hashMap(this))), this, jgetf_GET(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_genericProfile
    Return 0
    Return 0
End Function
Function GenericProfiles__m_add_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_put_2__hSO(GenericProfiles__uget_hashMap(this), l_name, GenericProfile__new_1(l_name))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(jm_getDefaultListModelHelper_0(this), l_name)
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
Function GenericProfiles__m_remove_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_remove_1__hS(GenericProfiles__uget_hashMap(this), l_name)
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
Function GenericProfiles__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_set%, l_nameArray%, l_size%, l_index%, jfirst_N73066%, l_genericProfile%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfilesData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(GenericProfiles__uget_hashMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N73066 = 1
    Repeat
        If (Not jfirst_N73066) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73066 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_genericProfile = jm_get_1__hO(GenericProfiles__uget_hashMap(this), jr_aget(l_nameArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_genericProfile, l_document))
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
Function GenericProfiles__m_toXmlDoc_0%(this%)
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
Function GenericProfiles__m_save_0%(this%)
    Local l_idFile%, l_idOutData%, l_documentString%
    l_idFile = FileOutputStream__new_1(GenericProfiles__uget_fileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idOutData = DataOutputStream__new_1(l_idFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_documentString = XmlDocumentHelper__s_toString_1__hO(jm_toXmlDoc_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_writeBytes_1__hS(l_idOutData, l_documentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_28f369bad981d954 "No Generic Profile: "
; jstr jls_56c1d47a444a4957 "No Generic Profile Named: "
; jstr jls_754db95bc85262f0 " availability was: "
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_88893ce45a117ecb "profiles.xml"
; jstr jls_94c36f04b6856320 "actions/"
; jstr jls_a802e3eaf83faae6 "Number Of Profiles Specified: "
; jstr jls_b11387e945d3cf9d "./modules/configs/profiles/"
; jstr jls_bf125d808e4fa68c " Name Node Node Children"
; jstr jls_c06284bcfc2ef7da " Configuration Profile Actions"
; jstr jls_c0789d34ea6e249c "Loaded: "

