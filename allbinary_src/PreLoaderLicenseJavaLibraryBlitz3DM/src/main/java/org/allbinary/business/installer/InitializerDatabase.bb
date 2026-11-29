; jpackage org.allbinary.business.installer
; jclass InitializerDatabase extends Object
; jfield InitializerDatabase logUtil adminDbUserName adminDbPassword adminJdbcDriver adminSchema adminServer adminPort initDb
Global InitializerDatabase__sinit% = 0
Global InitializerDatabase__sv_MAXDB% = 0
Function InitializerDatabase__sget_MAXDB%()
    InitializerDatabase__clinit()
    Return InitializerDatabase__sv_MAXDB
    Return 0
End Function
Function InitializerDatabase__sset_MAXDB%(v%)
    InitializerDatabase__clinit()
    InitializerDatabase__sv_MAXDB = v
    Return v
    Return 0
End Function
Global InitializerDatabase__sv_MAX% = 0
Function InitializerDatabase__sget_MAX%()
    InitializerDatabase__clinit()
    Return InitializerDatabase__sv_MAX
    Return 0
End Function
Function InitializerDatabase__sset_MAX%(v%)
    InitializerDatabase__clinit()
    InitializerDatabase__sv_MAX = v
    Return v
    Return 0
End Function
Global InitializerDatabase__sv_MIN% = 0
Function InitializerDatabase__sget_MIN%()
    InitializerDatabase__clinit()
    Return InitializerDatabase__sv_MIN
    Return 0
End Function
Function InitializerDatabase__sset_MIN%(v%)
    InitializerDatabase__clinit()
    InitializerDatabase__sv_MIN = v
    Return v
    Return 0
End Function
Global InitializerDatabase__sv_MINPASSWORD% = 0
Function InitializerDatabase__sget_MINPASSWORD%()
    InitializerDatabase__clinit()
    Return InitializerDatabase__sv_MINPASSWORD
    Return 0
End Function
Function InitializerDatabase__sset_MINPASSWORD%(v%)
    InitializerDatabase__clinit()
    InitializerDatabase__sv_MINPASSWORD = v
    Return v
    Return 0
End Function
Function InitializerDatabase__clinit%()
    If (InitializerDatabase__sinit <> 0) Then
        Return 0
    EndIf
    InitializerDatabase__sinit = 1
    Object__clinit()
    InitializerDatabase__sv_MAXDB = 30
    InitializerDatabase__sv_MAX = 16
    InitializerDatabase__sv_MIN = 4
    InitializerDatabase__sv_MINPASSWORD = 0
    Return 0
    Return 0
End Function
Function InitializerDatabase__initFields%(this%)
    InitializerDatabase__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__init_2%(this%, p_abeClientInformation%, p_map%)
    Local l_abeClientInformation%, l_map%, l_stringBuffer%, l_hashMap%, l_keys%, l_keyArray%
    Local l_size%, l_index%, jfirst_N71897%, l_key%, l_values%
    l_abeClientInformation = p_abeClientInformation
    l_map = p_map
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerDatabase__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keys = jm_keySet_0(l_map)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keys)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_index = 0
    jfirst_N71897 = 1
    Repeat
        If (Not jfirst_N71897) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71897 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(l_keyArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = jm_get_1__hS(l_map, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hOO(l_hashMap, jr_newString1(l_key), jr_newString1(jr_aget(l_values, 0)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_62bea52926e4d7ce))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_fd76f8f0567c8829))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_aget(l_values, 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(InitializerDatabase__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f6057c061fcaea74))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_2__hOO(this, l_abeClientInformation, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__new_2%(p_abeClientInformation%, p_map%)
    Local this%
    InitializerDatabase__clinit()
    this = jnew(jcid_InitializerDatabase, jsize_InitializerDatabase)
    InitializerDatabase__init_2(this, p_abeClientInformation, p_map)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitializerDatabase__init_b_2%(this%, p_abeClientInformation%, p_initHashMap%)
    Local l_abeClientInformation%, l_initHashMap%
    l_abeClientInformation = p_abeClientInformation
    l_initHashMap = p_initHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerDatabase__initFields(this)
    jm_getFormData_2__hOO(this, l_abeClientInformation, l_initHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__new_b_2%(p_abeClientInformation%, p_initHashMap%)
    Local this%
    InitializerDatabase__clinit()
    this = jnew(jcid_InitializerDatabase, jsize_InitializerDatabase)
    InitializerDatabase__init_b_2(this, p_abeClientInformation, p_initHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitializerDatabase__m_getFormData_2__pOO%(this%, p_abeClientInformation%, p_hashMap%)
    Local l_abeClientInformation%, l_hashMap%, l_initializerData%, l_dbConnectionInfo%, l_adminDbName%
    Local jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_hashMap = p_hashMap
    Repeat
        l_initializerData = InitializerData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminDbUserName_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_DBUSER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminDbPassword_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_DBPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminJdbcDriver_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_ADMINJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminSchema_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_ADMINSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminServer_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_ADMINSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAdminPort_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_ADMINPORT(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dbConnectionInfo = DbConnectionInfo__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminDbName = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setJdbcDriver_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminJdbcDriver_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setName_1__hS(l_dbConnectionInfo, l_adminDbName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setUserName_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminDbUserName_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPassword_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminDbPassword_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSchema_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminSchema_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setServer_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPort_1__hO(l_dbConnectionInfo, InitializerDatabase__u_getAdminPort_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitializerDatabase__uset_initDb(this, DynamicInitDb__new_2(l_abeClientInformation, l_dbConnectionInfo))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InitializerDatabase__uget_logUtil(this), jr_str(jls_8b217ea1744d2e0e), this, jr_str(jls_f6057c061fcaea74), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_isJdbcDriverValid_1__pS%(this%, p_jdbcDriverClassPathString%)
    Local l_jdbcDriverClassPathString%, jt_0%, l_e%, l_commonStrings%
    l_jdbcDriverClassPathString = p_jdbcDriverClassPathString
    Repeat
        jm_newInstance_0(Class__s_forName_1__hS(l_jdbcDriverClassPathString))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(InitializerDatabase__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_IS_VALID(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_isValid_0%(this%)
    Local l_isValid%, l_stringValidationUtil%
    l_isValid = 1
    If (jm_isJdbcDriverValid_1__hS(this, InitializerDatabase__uget_adminJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, InitializerDatabase__uget_adminDbUserName(this), InitializerDatabase__sget_MIN(), InitializerDatabase__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, InitializerDatabase__uget_adminDbPassword(this), InitializerDatabase__sget_MINPASSWORD(), InitializerDatabase__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    Return l_isValid
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getJdbcDriverValidationInfo_1__pS%(this%, p_jdbcDriver%)
    Local l_jdbcDriver%, l_stringBuffer%
    l_jdbcDriver = p_jdbcDriver
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cc86fc5542dcc6be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_jdbcDriver)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e034a5f1f20b166d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getInvalidInfo_0%(this%)
    Local l_isValid%, l_isJdbcDriversValid%, l_stringBuffer%, l_stringValidationUtil%
    l_isValid = 1
    l_isJdbcDriversValid = 1
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, InitializerDatabase__uget_adminJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hO(this, jm_getAdminJdbcDriver_0(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, InitializerDatabase__uget_adminDbUserName(this), InitializerDatabase__sget_MIN(), InitializerDatabase__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_89f8db01383d3c56), jr_strOfLong(InitializerDatabase__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(InitializerDatabase__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, InitializerDatabase__uget_adminDbPassword(this), InitializerDatabase__sget_MINPASSWORD(), InitializerDatabase__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_d5f2afb44bca6083), jr_strOfLong(InitializerDatabase__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(InitializerDatabase__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_isJdbcDriversValid = 0) Then
        jm_append_1__hS(l_stringBuffer, jm_getJdbcDriverSolutionInfo_0(InitializerData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_createUsers_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addUsers_0(InitializerDatabase__uget_initDb(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InitializerDatabase__uget_logUtil(this), jr_str(jls_35bd782dff68a718), this, jr_str(jls_b511b32a7a94b0c8), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_createDatabases_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDatabases_0(InitializerDatabase__uget_initDb(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InitializerDatabase__uget_logUtil(this), jr_str(jls_5d04af6e84d8362d), this, jr_str(jls_78a5b8c1f519727f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_createTables_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addTables_0(InitializerDatabase__uget_initDb(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InitializerDatabase__uget_logUtil(this), jr_str(jls_0a0255d2fc454dfd), this, jr_str(jls_b071edf5e35e3b51), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminDbUserName_0%(this%)
    Return InitializerDatabase__uget_adminDbUserName(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminDbUserName_1__pS%(this%, p_adminDbUserName%)
    Local l_adminDbUserName%
    l_adminDbUserName = p_adminDbUserName
    InitializerDatabase__uset_adminDbUserName(this, l_adminDbUserName)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminDbPassword_0%(this%)
    Return InitializerDatabase__uget_adminDbPassword(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminDbPassword_1__pS%(this%, p_adminDbPassword%)
    Local l_adminDbPassword%
    l_adminDbPassword = p_adminDbPassword
    InitializerDatabase__uset_adminDbPassword(this, l_adminDbPassword)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminJdbcDriver_0%(this%)
    Return InitializerDatabase__uget_adminJdbcDriver(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminJdbcDriver_1__pS%(this%, p_adminJdbcDriver%)
    Local l_adminJdbcDriver%
    l_adminJdbcDriver = p_adminJdbcDriver
    InitializerDatabase__uset_adminJdbcDriver(this, l_adminJdbcDriver)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminSchema_0%(this%)
    Return InitializerDatabase__uget_adminSchema(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminSchema_1__pS%(this%, p_adminSchema%)
    Local l_adminSchema%
    l_adminSchema = p_adminSchema
    InitializerDatabase__uset_adminSchema(this, l_adminSchema)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminServer_0%(this%)
    Return InitializerDatabase__uget_adminServer(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminServer_1__pS%(this%, p_adminServer%)
    Local l_adminServer%
    l_adminServer = p_adminServer
    InitializerDatabase__uset_adminServer(this, l_adminServer)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_getAdminPort_0%(this%)
    Return InitializerDatabase__uget_adminPort(this)
    Return 0
    Return 0
End Function
Function InitializerDatabase__m_setAdminPort_1__pS%(this%, p_adminPort%)
    Local l_adminPort%
    l_adminPort = p_adminPort
    InitializerDatabase__uset_adminPort(this, l_adminPort)
    Return 0
    Return 0
End Function
; jstr jls_0a0255d2fc454dfd "Unable to Create Tables"
; jstr jls_35bd782dff68a718 "Unable to Create Users"
; jstr jls_49bb11303a3667d1 " and > "
; jstr jls_5d04af6e84d8362d "Unable to Create Databases"
; jstr jls_62bea52926e4d7ce "key: "
; jstr jls_78a5b8c1f519727f "createDatabases()"
; jstr jls_89f8db01383d3c56 "Admin username should be < "
; jstr jls_8b217ea1744d2e0e "Unable to get form data"
; jstr jls_b071edf5e35e3b51 "createTables()"
; jstr jls_b511b32a7a94b0c8 "createUsers()"
; jstr jls_cc86fc5542dcc6be "The JDBC driver ("
; jstr jls_d5f2afb44bca6083 "Admin password should be < "
; jstr jls_ddc2177fa4848ba4 " characters in length.<br />"
; jstr jls_e034a5f1f20b166d ") you have provided is not valid.<br/>"
; jstr jls_f6057c061fcaea74 "getFormData()"
; jstr jls_fd76f8f0567c8829 " Value: "

