; jpackage org.allbinary.business.user.address
; jclass StreetAddress extends Object
; jfield StreetAddress logUtil id name street city state code country isDefault
Global StreetAddress__sinit% = 0
Function StreetAddress__clinit%()
    If (StreetAddress__sinit <> 0) Then
        Return 0
    EndIf
    StreetAddress__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StreetAddress__initFields%(this%)
    StreetAddress__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_isDefault(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    Return 0
    Return 0
End Function
Function StreetAddress__new_0%()
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__init_1%(this%, p_node%)
    Local l_node%, l_nameNode%, l_streetNode%, l_cityNode%, l_stateNode%, l_codeNode%, l_countryNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    l_nameNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_name(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_nameNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_streetNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_STREET(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_street(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_streetNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cityNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_CITY(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_city(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_cityNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stateNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_STATE(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_state(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_stateNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_codeNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_CODE(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_code(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_codeNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_countryNode = DomSearchHelper__s_getNode_2__hSU(StreetAddressData__sget_COUNTRY(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_country(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_countryNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__new_1%(p_node%)
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__init_b_1%(this%, p_streetAddress%)
    Local l_streetAddress%
    l_streetAddress = p_streetAddress
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    StreetAddress__uset_id(this, jm_getId_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_name(this, jm_getName_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_street(this, jm_getStreet_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_city(this, jm_getCity_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_state(this, jm_getState_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_code(this, jm_getCode_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_country(this, jm_getCountry_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_isDefault(this, jm_isDefault_0(l_streetAddress))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__new_b_1%(p_streetAddress%)
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_b_1(this, p_streetAddress)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__init_c_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    jm_setId_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStreet_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_STREET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCity_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_CITY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setState_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_STATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCode_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_CODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCountry_1__hU(this, jm_getParameter_1__hS(l_request, StreetAddressData__sget_COUNTRY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__new_c_1%(p_request%)
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_c_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__init_6%(this%, p_name%, p_street%, p_city%, p_state%, p_code%, p_country%)
    Local l_name%, l_street%, l_city%, l_state%, l_code%, l_country%
    l_name = p_name
    l_street = p_street
    l_city = p_city
    l_state = p_state
    l_code = p_code
    l_country = p_country
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    StreetAddress__uset_name(this, l_name)
    StreetAddress__uset_street(this, l_street)
    StreetAddress__uset_city(this, l_city)
    StreetAddress__uset_state(this, l_state)
    StreetAddress__uset_code(this, l_code)
    StreetAddress__uset_country(this, l_country)
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__new_6%(p_name%, p_street%, p_city%, p_state%, p_code%, p_country%)
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_6(this, p_name, p_street, p_city, p_state, p_code, p_country)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__init_d_1%(this%, p_address%)
    Local l_address%, l_def%, jt_0%
    l_address = p_address
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__initFields(this)
    StreetAddress__uset_id(this, jm_get_1__hS(l_address, StreetAddressData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_name(this, jm_get_1__hS(l_address, StreetAddressData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_street(this, jm_get_1__hS(l_address, StreetAddressData__sget_STREET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_city(this, jm_get_1__hS(l_address, StreetAddressData__sget_CITY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_state(this, jm_get_1__hS(l_address, StreetAddressData__sget_STATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_code(this, jm_get_1__hS(l_address, StreetAddressData__sget_CODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddress__uset_country(this, jm_get_1__hS(l_address, StreetAddressData__sget_COUNTRY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_def = jm_get_1__hS(l_address, StreetAddressData__sget_DEFAULT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_def <> 0)
    If jt_0 Then
        jt_0 = (jm_compareTo_1__hS(l_def, StreetAddressData__sget_DEFAULT()) = 0)
    EndIf
    If jt_0 Then
        StreetAddress__uset_isDefault(this, 1)
    Else
        StreetAddress__uset_isDefault(this, 0)
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__new_d_1%(p_address%)
    Local this%
    StreetAddress__clinit()
    this = jnew(jcid_StreetAddress, jsize_StreetAddress)
    StreetAddress__init_d_1(this, p_address)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddress__m_log_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StreetAddress__uget_logUtil(this), jr_concat(jr_str(jls_42d36b6f5608a8f2), jr_strOf(jm_toHashMap_0(this))), this, jr_str(jls_dc1d71bbb5c4d2a5))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddress__m_setId_1__pS%(this%, p_id%)
    Local l_id%
    l_id = p_id
    StreetAddress__uset_id(this, l_id)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    StreetAddress__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setStreet_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StreetAddress__uset_street(this, l_value)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setCity_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StreetAddress__uset_city(this, l_value)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setState_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StreetAddress__uset_state(this, l_value)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setCode_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StreetAddress__uset_code(this, l_value)
    Return 0
    Return 0
End Function
Function StreetAddress__m_setCountry_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StreetAddress__uset_country(this, l_value)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getName_0%(this%)
    Return StreetAddress__uget_name(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getStreet_0%(this%)
    Return StreetAddress__uget_street(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getCity_0%(this%)
    Return StreetAddress__uget_city(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getState_0%(this%)
    Return StreetAddress__uget_state(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getCode_0%(this%)
    Return StreetAddress__uget_code(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getCountry_0%(this%)
    Return StreetAddress__uget_country(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_getId_0%(this%)
    Return StreetAddress__uget_id(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_isDefault_0%(this%)
    Return StreetAddress__uget_isDefault(this)
    Return 0
    Return 0
End Function
Function StreetAddress__m_isEmpty_0%(this%)
    Local l_EMPTY_STRING%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    Local jt_10%
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getName_0(this) = 0)
    If jt_0 Then
        jt_0 = (jm_compareTo_1__hS(jm_getName_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_getStreet_0(this) = 0)
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (jm_compareTo_1__hS(jm_getStreet_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_3 = jt_2
    If jt_3 Then
        jt_3 = (jm_getCity_0(this) = 0)
    EndIf
    jt_4 = jt_3
    If jt_4 Then
        jt_4 = (jm_compareTo_1__hS(jm_getCity_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_5 = jt_4
    If jt_5 Then
        jt_5 = (jm_getState_0(this) = 0)
    EndIf
    jt_6 = jt_5
    If jt_6 Then
        jt_6 = (jm_compareTo_1__hS(jm_getState_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_7 = jt_6
    If jt_7 Then
        jt_7 = (jm_getCode_0(this) = 0)
    EndIf
    jt_8 = jt_7
    If jt_8 Then
        jt_8 = (jm_compareTo_1__hS(jm_getCode_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_9 = jt_8
    If jt_9 Then
        jt_9 = (jm_getCountry_0(this) = 0)
    EndIf
    jt_10 = jt_9
    If jt_10 Then
        jt_10 = (jm_compareTo_1__hS(jm_getCountry_0(this), l_EMPTY_STRING) = 0)
    EndIf
    If jt_10 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function StreetAddress__m_isValid_0%(this%)
    Local l_EMPTY_STRING%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    Local jt_10%
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getName_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(jm_getName_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_getStreet_0(this) = 0)
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (jm_compareTo_1__hS(jm_getStreet_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_3 = jt_2
    If Not jt_3 Then
        jt_3 = (jm_getCity_0(this) = 0)
    EndIf
    jt_4 = jt_3
    If Not jt_4 Then
        jt_4 = (jm_compareTo_1__hS(jm_getCity_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_5 = jt_4
    If Not jt_5 Then
        jt_5 = (jm_getState_0(this) = 0)
    EndIf
    jt_6 = jt_5
    If Not jt_6 Then
        jt_6 = (jm_compareTo_1__hS(jm_getState_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_7 = jt_6
    If Not jt_7 Then
        jt_7 = (jm_getCode_0(this) = 0)
    EndIf
    jt_8 = jt_7
    If Not jt_8 Then
        jt_8 = (jm_compareTo_1__hS(jm_getCode_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_9 = jt_8
    If Not jt_9 Then
        jt_9 = (jm_getCountry_0(this) = 0)
    EndIf
    jt_10 = jt_9
    If Not jt_10 Then
        jt_10 = (jm_compareTo_1__hS(jm_getCountry_0(this), l_EMPTY_STRING) = 0)
    EndIf
    If jt_10 Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StreetAddress__m_validationInfo_0%(this%)
    Local l_stringBuffer%, l_stringValidationUtil%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c0114b8693ae5260))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, jm_getName_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e8078c8da633f775))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hOII(l_stringValidationUtil, jm_getStreet_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e79a6ae2f405dfed))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hOII(l_stringValidationUtil, jm_getCity_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_67d0405d4159ee12))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hOII(l_stringValidationUtil, jm_getState_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c8965ad9f57c6938))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hOII(l_stringValidationUtil, jm_getCode_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_2835a0124aa5162a))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isValidRequired_3__hOII(l_stringValidationUtil, jm_getCountry_0(this), StreetAddressData__sget_MIN(), StreetAddressData__sget_MAX()) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_0bd12edbd9fe113b))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_199572db6113ce1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function StreetAddress__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StreetAddress__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, jt_0%, l_e%, l_commonStrings%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, StreetAddressData__sget_FORM())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, jm_toXmlNode_1__hO(this, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(StreetAddress__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_5670b1fb017ad506), l_e)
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
Function StreetAddress__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_ID(), StreetAddress__uget_id(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_NAME(), StreetAddress__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_STREET(), StreetAddress__uget_street(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_CITY(), StreetAddress__uget_city(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_STATE(), StreetAddress__uget_state(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_CODE(), StreetAddress__uget_code(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, StreetAddressData__sget_COUNTRY(), StreetAddress__uget_country(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function StreetAddress__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_stringUtil%, l_hashMap%, l_keySet%, l_keyArray%, l_size%, l_node%, l_i%
    Local jfirst_N77957%, l_name%, l_value%
    l_document = p_document
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_node = jm_createElement_1__hS(l_document, StreetAddressData__sget_ADDRESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N77957 = 1
    Repeat
        If (Not jfirst_N77957) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N77957 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, l_name))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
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
; jstr jls_0bd12edbd9fe113b "Please enter a valid country"
; jstr jls_199572db6113ce1e "<br></br>"
; jstr jls_2835a0124aa5162a "Please enter a valid zipcode"
; jstr jls_42d36b6f5608a8f2 "Created Address: ~000A"
; jstr jls_5670b1fb017ad506 "toValidationInfoNode"
; jstr jls_67d0405d4159ee12 "Please enter a valid city"
; jstr jls_c0114b8693ae5260 "Address Failed To Validate - All fields must contain data.<br></br>"
; jstr jls_c8965ad9f57c6938 "Please enter a valid state"
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_e79a6ae2f405dfed "Please enter a valid street"
; jstr jls_e8078c8da633f775 "Please enter a valid name"

