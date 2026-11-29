; jpackage org.allbinary.business.installer
; jclass Initializer extends Object
; jfield Initializer logUtil userJdbcDriver userName userUserName userPassword userSchema userServer userPort historyJdbcDriver historyName historyUserName historyPassword historySchema historyServer historyPort logJdbcDriver logName logUserName logPassword logSchema logServer logPort inventoryJdbcDriver inventoryName inventoryUserName inventoryPassword inventorySchema inventoryServer inventoryPort staticPagesJdbcDriver staticPagesName staticPagesUserName staticPagesPassword staticPagesSchema staticPagesServer staticPagesPort
Global Initializer__sinit% = 0
Global Initializer__sv_MAXDB% = 0
Function Initializer__sget_MAXDB%()
    Initializer__clinit()
    Return Initializer__sv_MAXDB
    Return 0
End Function
Function Initializer__sset_MAXDB%(v%)
    Initializer__clinit()
    Initializer__sv_MAXDB = v
    Return v
    Return 0
End Function
Global Initializer__sv_MAX% = 0
Function Initializer__sget_MAX%()
    Initializer__clinit()
    Return Initializer__sv_MAX
    Return 0
End Function
Function Initializer__sset_MAX%(v%)
    Initializer__clinit()
    Initializer__sv_MAX = v
    Return v
    Return 0
End Function
Global Initializer__sv_MIN% = 0
Function Initializer__sget_MIN%()
    Initializer__clinit()
    Return Initializer__sv_MIN
    Return 0
End Function
Function Initializer__sset_MIN%(v%)
    Initializer__clinit()
    Initializer__sv_MIN = v
    Return v
    Return 0
End Function
Global Initializer__sv_MINPASSWORD% = 0
Function Initializer__sget_MINPASSWORD%()
    Initializer__clinit()
    Return Initializer__sv_MINPASSWORD
    Return 0
End Function
Function Initializer__sset_MINPASSWORD%(v%)
    Initializer__clinit()
    Initializer__sv_MINPASSWORD = v
    Return v
    Return 0
End Function
Function Initializer__clinit%()
    If (Initializer__sinit <> 0) Then
        Return 0
    EndIf
    Initializer__sinit = 1
    Object__clinit()
    Initializer__sv_MAXDB = 30
    Initializer__sv_MAX = 16
    Initializer__sv_MIN = 4
    Initializer__sv_MINPASSWORD = 0
    Return 0
    Return 0
End Function
Function Initializer__initFields%(this%)
    Initializer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Initializer__init_1%(this%, p_map%)
    Local l_map%, l_stringBuffer%, l_hashMap%, l_keys%, l_keyArray%, l_size%, l_index%, jfirst_N72888%
    Local l_key%, l_values%
    l_map = p_map
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Initializer__initFields(this)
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
    jfirst_N72888 = 1
    Repeat
        If (Not jfirst_N72888) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72888 = 0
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
        jm_putF_3__hSOS(Initializer__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f6057c061fcaea74))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Initializer__new_1%(p_map%)
    Local this%
    Initializer__clinit()
    this = jnew(jcid_Initializer, jsize_Initializer)
    Initializer__init_1(this, p_map)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Initializer__init_b_1%(this%, p_initHashMap%)
    Local l_initHashMap%
    l_initHashMap = p_initHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Initializer__initFields(this)
    jm_getFormData_1__hO(this, l_initHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Initializer__new_b_1%(p_initHashMap%)
    Local this%
    Initializer__clinit()
    this = jnew(jcid_Initializer, jsize_Initializer)
    Initializer__init_b_1(this, p_initHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Initializer__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_initializerData%, jt_0%, l_e%
    l_hashMap = p_hashMap
    Repeat
        l_initializerData = InitializerData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userJdbcDriver(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userName(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userUserName(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERUSERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userPassword(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userSchema(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userServer(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_userPort(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMERPORT(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyJdbcDriver(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyName(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyUserName(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYUSERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyPassword(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historySchema(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyServer(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_historyPort(this, jm_get_1__hS(l_hashMap, jgetf_HISTORYPORT(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logJdbcDriver(this, jm_get_1__hS(l_hashMap, jgetf_LOGJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logName(this, jm_get_1__hS(l_hashMap, jgetf_LOGNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logUserName(this, jm_get_1__hS(l_hashMap, jgetf_LOGUSERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logPassword(this, jm_get_1__hS(l_hashMap, jgetf_LOGPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logSchema(this, jm_get_1__hS(l_hashMap, jgetf_LOGSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logServer(this, jm_get_1__hS(l_hashMap, jgetf_LOGSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_logPort(this, jm_get_1__hS(l_hashMap, jgetf_LOGPORT(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryJdbcDriver(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryName(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryUserName(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYUSERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryPassword(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventorySchema(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryServer(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_inventoryPort(this, jm_get_1__hS(l_hashMap, jgetf_INVENTORYPORT(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesJdbcDriver(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESJDBCDRIVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesName(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesUserName(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESUSERNAME(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesPassword(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESPASSWORD(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesSchema(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESSCHEMA(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesServer(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESSERVER(l_initializerData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Initializer__uset_staticPagesPort(this, jm_get_1__hS(l_hashMap, jgetf_STATICPAGESPORT(l_initializerData)))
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
        jm_put_4__hSOSU(Initializer__uget_logUtil(this), jr_str(jls_8b217ea1744d2e0e), this, jr_str(jls_f6057c061fcaea74), l_e)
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
Function Initializer__m_isJdbcDriverValid_1__pS%(this%, p_jdbcDriverClassPathString%)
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
            jm_put_4__hSOSU(Initializer__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_IS_VALID(l_commonStrings), l_e)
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
Function Initializer__m_isValid_0%(this%)
    Local l_isValid%, l_stringValidationUtil%
    l_isValid = 1
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_userJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_historyJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_logJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_inventoryJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_staticPagesJdbcDriver(this)) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        l_isValid = 0
    EndIf
    Return l_isValid
    Return 0
    Return 0
End Function
Function Initializer__m_getJdbcDriverValidationInfo_1__pS%(this%, p_jdbcDriver%)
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
Function Initializer__m_getJdbcDriverSolutionInfo_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_971a1e30e1750ea4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7614ebb5d37e92a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e87dfa40898a005b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c026cc325251142f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_475ec889cbb98147))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_459125f85c58c1ec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7465a01b49f8863d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_92b39b3d14841c7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_95fb73f2738457a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function Initializer__m_getInvalidInfo_0%(this%)
    Local l_isJdbcDriversValid%, l_stringBuffer%, l_stringValidationUtil%
    l_isJdbcDriversValid = 1
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_userJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hS(this, Initializer__uget_userJdbcDriver(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_2412672e051001fa), jr_strOfLong(Initializer__sget_MAXDB())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_dfd5fc9ef9acfed5), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_userPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_4d0249a2ea601e18), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_historyJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hS(this, Initializer__uget_historyJdbcDriver(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_9615b92079ad510e), jr_strOfLong(Initializer__sget_MAXDB())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_0d537a030865c2a0), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_historyPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_924319f92cefa124), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_logJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hS(this, Initializer__uget_logJdbcDriver(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_83434863fb6a8c12), jr_strOfLong(Initializer__sget_MAXDB())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_3428fa0fc0610efc), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_logPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_f88e3052f8088e78), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_inventoryJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hS(this, Initializer__uget_inventoryJdbcDriver(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_0098df7cca0d3137), jr_strOfLong(Initializer__sget_MAXDB())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_3b175df8993c81c1), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_inventoryPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_7f19ba5e01877f3e), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isJdbcDriverValid_1__hS(this, Initializer__uget_staticPagesJdbcDriver(this)) = 0) Then
        l_isJdbcDriversValid = 0
        jm_append_1(l_stringBuffer, jr_strOf(jm_getJdbcDriverValidationInfo_1__hS(this, Initializer__uget_staticPagesJdbcDriver(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesName(this), Initializer__sget_MIN(), Initializer__sget_MAXDB()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_722c3017933d60d8), jr_strOfLong(Initializer__sget_MAXDB())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesUserName(this), Initializer__sget_MIN(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_70b70125c80e3578), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MIN())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidNotRequired_3__hSII(l_stringValidationUtil, Initializer__uget_staticPagesPassword(this), Initializer__sget_MINPASSWORD(), Initializer__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_ab81f91c01826753), jr_strOfLong(Initializer__sget_MAX())), jr_str(jls_49bb11303a3667d1)), jr_strOfLong(Initializer__sget_MINPASSWORD())), jr_str(jls_ddc2177fa4848ba4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_isJdbcDriversValid = 0) Then
        jm_append_1(l_stringBuffer, jr_strOf(Initializer__u_getJdbcDriverSolutionInfo_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function Initializer__m_set_0%(this%)
    Local l_userDbInitInfo%, l_historyDbInitInfo%, l_logDbInitInfo%, l_staticPagesDbInitInfo%
    Local l_inventoryDbInitInfo%
    jm_putF_3__hSOS(Initializer__uget_logUtil(this), jr_str(jls_3be5514d5f449cf8), this, jr_str(jls_4d3be1c35a72b936))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userDbInitInfo = UserDbInitInfo__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setJdbcDriver_1__hS(l_userDbInitInfo, Initializer__uget_userJdbcDriver(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_userDbInitInfo, Initializer__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(l_userDbInitInfo, Initializer__uget_userUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(l_userDbInitInfo, Initializer__uget_userPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSchema_1__hS(l_userDbInitInfo, Initializer__uget_userSchema(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(l_userDbInitInfo, Initializer__uget_userServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPort_1__hS(l_userDbInitInfo, Initializer__uget_userPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHasRead_1__hZ(l_userDbInitInfo, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_0(l_userDbInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_historyDbInitInfo = HistoryDbInitInfo__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setJdbcDriver_1__hS(l_historyDbInitInfo, Initializer__uget_historyJdbcDriver(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_historyDbInitInfo, Initializer__uget_historyName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(l_historyDbInitInfo, Initializer__uget_historyUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(l_historyDbInitInfo, Initializer__uget_historyPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSchema_1__hS(l_historyDbInitInfo, Initializer__uget_historySchema(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(l_historyDbInitInfo, Initializer__uget_historyServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPort_1__hS(l_historyDbInitInfo, Initializer__uget_historyPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHasRead_1__hZ(l_historyDbInitInfo, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_0(l_historyDbInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logDbInitInfo = LogDbInitInfo__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setJdbcDriver_1__hS(l_logDbInitInfo, Initializer__uget_logJdbcDriver(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_logDbInitInfo, Initializer__uget_logName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(l_logDbInitInfo, Initializer__uget_logUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(l_logDbInitInfo, Initializer__uget_logPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSchema_1__hS(l_logDbInitInfo, Initializer__uget_logSchema(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(l_logDbInitInfo, Initializer__uget_logServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPort_1__hS(l_logDbInitInfo, Initializer__uget_logPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHasRead_1__hZ(l_logDbInitInfo, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_0(l_logDbInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_staticPagesDbInitInfo = StaticPagesDbInitInfo__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setJdbcDriver_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesJdbcDriver(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSchema_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesSchema(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPort_1__hS(l_staticPagesDbInitInfo, Initializer__uget_staticPagesPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHasRead_1__hZ(l_staticPagesDbInitInfo, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_0(l_staticPagesDbInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventoryDbInitInfo = InventoryDbInitInfo__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setJdbcDriver_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryJdbcDriver(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSchema_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventorySchema(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPort_1__hS(l_inventoryDbInitInfo, Initializer__uget_inventoryPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHasRead_1__hZ(l_inventoryDbInitInfo, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_0(l_inventoryDbInitInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Initializer__uget_logUtil(this), jr_str(jls_968aaecd5f4d5a3d), this, jr_str(jls_4d3be1c35a72b936))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0098df7cca0d3137 "Inventory db should be < "
; jstr jls_0d537a030865c2a0 "History db username should be < "
; jstr jls_2412672e051001fa "User db name should be < "
; jstr jls_3428fa0fc0610efc "Log db username should be < "
; jstr jls_3b175df8993c81c1 "Inventory db username should be < "
; jstr jls_3be5514d5f449cf8 "Creating DB connection files"
; jstr jls_459125f85c58c1ec "2. The JDBC driver you specified does not exit.<br/>"
; jstr jls_475ec889cbb98147 "Solution 3: Add the JDBC driver to the WEB-INF/lib directory where you installed this webapp.<br/>"
; jstr jls_49bb11303a3667d1 " and > "
; jstr jls_4d0249a2ea601e18 "User DB password should be < "
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_62bea52926e4d7ce "key: "
; jstr jls_70b70125c80e3578 "Static Pages db username should be < "
; jstr jls_722c3017933d60d8 "Static Pages db should be < "
; jstr jls_7465a01b49f8863d "Solution: Get a JDBC driver. <br/>"
; jstr jls_7614ebb5d37e92a3 "1. A JDBC driver you specified is not in your classpath.<br/>"
; jstr jls_7f19ba5e01877f3e "Inventory DB password should be < "
; jstr jls_83434863fb6a8c12 "Log db should be < "
; jstr jls_8b217ea1744d2e0e "Unable to get form data"
; jstr jls_924319f92cefa124 "History db password should be < "
; jstr jls_92b39b3d14841c7b "3. The JDBC driver you specified is not valid.<br/>"
; jstr jls_95fb73f2738457a9 "Solution: Use a valid JDBC driver.<p/>"
; jstr jls_9615b92079ad510e "History db should be < "
; jstr jls_968aaecd5f4d5a3d "Created DB connection files"
; jstr jls_971a1e30e1750ea4 "The following describes the possible problems and solutions regarding the Jdbc Driver error(s):<p/>"
; jstr jls_ab81f91c01826753 "Static Pages DB password should be < "
; jstr jls_c026cc325251142f "Solution 2: Add the directory that contains the JDBC driver to the classpath.<br/>"
; jstr jls_cc86fc5542dcc6be "The JDBC driver ("
; jstr jls_ddc2177fa4848ba4 " characters in length.<br />"
; jstr jls_dfd5fc9ef9acfed5 "User db username should be < "
; jstr jls_e034a5f1f20b166d ") you have provided is not valid.<br/>"
; jstr jls_e87dfa40898a005b "Solution 1: Move the JDBC driver into any directory specified in the existing classpath. <br/>"
; jstr jls_f6057c061fcaea74 "getFormData()"
; jstr jls_f88e3052f8088e78 "Log db password should be < "
; jstr jls_fd76f8f0567c8829 " Value: "

