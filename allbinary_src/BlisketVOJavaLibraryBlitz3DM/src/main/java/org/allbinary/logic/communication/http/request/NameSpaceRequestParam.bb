; jpackage org.allbinary.logic.communication.http.request
; jclass NameSpaceRequestParam extends Object
; jfield NameSpaceRequestParam logUtil nameSpaceVector nameSpacePropertiesHashMap value
Global NameSpaceRequestParam__sinit% = 0
Function NameSpaceRequestParam__clinit%()
    If (NameSpaceRequestParam__sinit <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParam__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__initFields%(this%)
    NameSpaceRequestParam__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__init_2%(this%, p_nameSpace%, p_value%)
    Local l_nameSpace%, l_value%, l_beginIndex%, l_packages%, l_sepTokenizer%, l_nameSpaceWithPropertiesVector%
    Local l_nameSpaceAndPropertiesTokenizer%, l_packageIndex%, l_list%, l_index%, l_size%, jt_0%
    Local jt_1%, l_nameSpaceWithProperties%, l_nameSpaceAndPropertiesVector%, l_packageName%
    Local l_properties%, l_packagePropertiesHashMap%
    l_nameSpace = p_nameSpace
    l_value = p_value
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParam__initFields(this)
    NameSpaceRequestParam__uset_nameSpaceVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParam__uset_nameSpacePropertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParam__uset_value(this, l_value)
    l_beginIndex = jm_indexOf_1__hS(l_nameSpace, NameSpaceRequestParamData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_beginIndex < 0) Then
        jthrow(Exception__new_1(jr_str(jls_2b3f37716d8579c8)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_packages = jm_substring_1__hI(l_nameSpace, ((l_beginIndex + jm_length_0(NameSpaceRequestParamData__sget_NAME())) + jm_length_0(NameSpaceRequestParamData__sget_SEP())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sepTokenizer = Tokenizer__new_1(NameSpaceRequestParamData__sget_SEP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameSpaceWithPropertiesVector = jm_getTokensFromString_2__hSO(l_sepTokenizer, l_packages, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_5198f99ccbbdab43), jm_toString_0(l_nameSpaceWithPropertiesVector)), this, jr_str(jls_701455b3d0d14a8e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_nameSpaceAndPropertiesTokenizer = Tokenizer__new_1(NameSpaceRequestParamData__sget_PROPERTIES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_packageIndex = 0
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_size = jm_size_0(l_nameSpaceWithPropertiesVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_index < l_size)
        jt_1 = l_nameSpaceWithPropertiesVector
        jt_0 = l_index
        l_index = l_index + 1
        l_nameSpaceWithProperties = jm_get_1__hI(jt_1, jt_0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nameSpaceAndPropertiesVector = jm_getTokensFromString_2__hSO(l_nameSpaceAndPropertiesTokenizer, l_nameSpaceWithProperties, l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_642a78ca8d360f4f), jm_toString_0(l_nameSpaceAndPropertiesVector)), this, jr_str(jls_701455b3d0d14a8e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_size_0(l_nameSpaceAndPropertiesVector) > 0) Then
            l_packageName = jm_get_1__hI(l_nameSpaceAndPropertiesVector, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_packageName = 0) Then
                jthrow(Exception__new_1(jr_str(jls_32b356a588d8b51a)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hS(NameSpaceRequestParam__uget_nameSpaceVector(this), l_packageName)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_size_0(l_nameSpaceAndPropertiesVector) > 1) Then
                l_properties = jm_get_1__hI(l_nameSpaceAndPropertiesVector, 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_packagePropertiesHashMap = jm_generatePackagePropertiesHashMap_1__hS(this, l_properties)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSO(NameSpaceRequestParam__uget_nameSpacePropertiesHashMap(this), jr_strOfLong(l_packageIndex), l_packagePropertiesHashMap)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_packageIndex = (l_packageIndex + 1)
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_7636d81a2cb23d84), jm_toString_0(NameSpaceRequestParam__uget_nameSpaceVector(this))), this, jr_str(jls_701455b3d0d14a8e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__new_2%(p_nameSpace%, p_value%)
    Local this%
    NameSpaceRequestParam__clinit()
    this = jnew(jcid_NameSpaceRequestParam, jsize_NameSpaceRequestParam)
    NameSpaceRequestParam__init_2(this, p_nameSpace, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NameSpaceRequestParam__m_getPackages_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_7636d81a2cb23d84), jm_toString_0(NameSpaceRequestParam__uget_nameSpaceVector(this))), this, jr_str(jls_bf40b86cabc960d0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return NameSpaceRequestParam__uget_nameSpaceVector(this)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__m_getPackageProperties_1__pI%(this%, p_packageIndex%)
    Local l_packageIndex%, l_packagePropertiesHashMap%
    l_packageIndex = p_packageIndex
    l_packagePropertiesHashMap = jm_get_1__hS(NameSpaceRequestParam__uget_nameSpacePropertiesHashMap(this), jr_strOfLong(l_packageIndex))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_packagePropertiesHashMap = 0) Then
        l_packagePropertiesHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_0168a832999863d2), jm_toString_0(l_packagePropertiesHashMap)), this, jr_str(jls_a648f3a85da37fb4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_packagePropertiesHashMap
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__m_getValue_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_str(jls_fde1766379493c05), NameSpaceRequestParam__uget_value(this)), this, jr_str(jls_9ed1ec6ece992861))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return NameSpaceRequestParam__uget_value(this)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParam__m_generatePackagePropertiesHashMap_1__pS%(this%, p_properties%)
    Local l_properties%, l_propertiesTokenizer%, l_packagePropertiesHashMap%, l_propertyVector%
    Local l_list%, l_propertyTokenizer%, l_index%, l_size%, l_property%, l_propertyNameValueVector%
    Local l_index2%, jt_0%, jt_1%, l_propertyName%, jt_2%, jt_3%, l_propertyValue%
    l_properties = p_properties
    l_propertiesTokenizer = Tokenizer__new_1(NameSpaceRequestParamData__sget_PROPERTIESSEPARATOR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_packagePropertiesHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyVector = jm_getTokensFromString_2__hSO(l_propertiesTokenizer, l_properties, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyTokenizer = Tokenizer__new_1(jgetf_EQUALS(HtmlNameMathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_size = jm_size_0(l_propertyVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_index < l_size)
        l_property = jm_get_1__hI(l_propertyVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_propertyNameValueVector = jm_getTokensFromString_2__hSO(l_propertyTokenizer, l_property, l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        While (l_index2 < jm_size_0(l_propertyNameValueVector))
            jt_1 = l_propertyNameValueVector
            jt_0 = l_index2
            l_index2 = l_index2 + 1
            l_propertyName = jm_get_1__hI(jt_1, jt_0)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_size_0(l_propertyNameValueVector) > 1) Then
                jt_3 = l_propertyNameValueVector
                jt_2 = l_index2
                l_index2 = l_index2 + 1
                l_propertyValue = jm_get_1__hI(jt_3, jt_2)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(NameSpaceRequestParam__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_eabc224bca108a3f), l_propertyName), jr_str(jls_28601f75d43deb53)), l_propertyValue), this, jr_str(jls_9d8f1fec552f0c38))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_put_2__hSS(l_packagePropertiesHashMap, l_propertyName, l_propertyValue)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_put_2__hSS(l_packagePropertiesHashMap, l_propertyName, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_packagePropertiesHashMap
    Return 0
    Return 0
End Function
; jstr jls_0168a832999863d2 "Package Properties: "
; jstr jls_28601f75d43deb53 "~000AProperty Value: "
; jstr jls_2b3f37716d8579c8 "Not a NameSpaceRequest"
; jstr jls_32b356a588d8b51a "Package Name Is Null"
; jstr jls_5198f99ccbbdab43 "~000ASep Tokens: "
; jstr jls_642a78ca8d360f4f "~000APackageName and PackageName Properties Tokens: "
; jstr jls_701455b3d0d14a8e "NameSpaceRequestParam()"
; jstr jls_7636d81a2cb23d84 "NameSpace: "
; jstr jls_9d8f1fec552f0c38 "generatePackagePropertiesHashMap()"
; jstr jls_9ed1ec6ece992861 "getValue()"
; jstr jls_a648f3a85da37fb4 "getPackagesProperties()"
; jstr jls_bf40b86cabc960d0 "getPackages()"
; jstr jls_eabc224bca108a3f "~000AProperty Name: "
; jstr jls_fde1766379493c05 "~000AValue: "

