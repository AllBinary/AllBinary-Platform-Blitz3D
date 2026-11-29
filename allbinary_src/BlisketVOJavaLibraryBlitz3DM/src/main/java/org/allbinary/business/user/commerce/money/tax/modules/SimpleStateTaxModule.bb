; jpackage org.allbinary.business.user.commerce.money.tax.modules
; jclass SimpleStateTaxModule extends Object implements TaxModuleInterface
; jfield SimpleStateTaxModule logUtil commonStrings streetAddress storeFrontInterface ALL STATETAXPATH STATETAXFILE document
Global SimpleStateTaxModule__sinit% = 0
Function SimpleStateTaxModule__clinit%()
    If (SimpleStateTaxModule__sinit <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SimpleStateTaxModule__initFields%(this%)
    SimpleStateTaxModule__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__uset_ALL(this, jgetf_STAR(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__uset_STATETAXPATH(this, jr_str(jls_8dcba5ba3259b0d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__uset_STATETAXFILE(this, jr_str(jls_645e911caaca99b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleStateTaxModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__initFields(this)
    Return 0
    Return 0
End Function
Function SimpleStateTaxModule__new_0%()
    Local this%
    SimpleStateTaxModule__clinit()
    this = jnew(jcid_SimpleStateTaxModule, jsize_SimpleStateTaxModule)
    SimpleStateTaxModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleStateTaxModule__m_getTaxRate_2__pOO%(this%, p_streetAddress%, p_storeFrontInterface%)
    Local l_streetAddress%, l_storeFrontInterface%, l_fileAbPath%, l_data%, l_state%, l_country%
    Local l_nodeList%, l_index%, jfirst_N72908%, l_node%, l_taxNodeChildren%, l_streetAddressNode%
    Local l_taxableStreetAddress%, l_stringValidationUtil%, jt_0%, jt_1%, jt_2%, jt_3%, l_rateNode%
    Local l_taxRate%, l_taxRateFloat%
    l_streetAddress = p_streetAddress
    l_storeFrontInterface = p_storeFrontInterface
    SimpleStateTaxModule__uset_streetAddress(this, l_streetAddress)
    SimpleStateTaxModule__uset_storeFrontInterface(this, l_storeFrontInterface)
    l_fileAbPath = AbPath__new_2(jr_concat(jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getName_0(SimpleStateTaxModule__uget_storeFrontInterface(this))), SimpleStateTaxModule__uget_STATETAXPATH(this)), SimpleStateTaxModule__uget_STATETAXFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0())), l_fileAbPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleStateTaxModule__uset_document(this, DomDocumentHelper__s_create_1__hS(l_data))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAX(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(SimpleStateTaxModule__uget_logUtil(this), jr_concat(jr_str(jls_0737cdf06c77b5d3), XmlDocumentHelper__s_toString_1__hO(SimpleStateTaxModule__uget_document(this))), this, jr_str(jls_396174ffd63d7ed0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_state = jm_getState_0(SimpleStateTaxModule__uget_streetAddress(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_country = jm_getCountry_0(SimpleStateTaxModule__uget_streetAddress(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_state = jm_toUpperCase_0(l_state)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getElementsByTagName_1__hS(SimpleStateTaxModule__uget_document(this), TaxData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72908 = 1
    Repeat
        If (Not jfirst_N72908) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72908 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_taxNodeChildren = jm_getChildNodes_0(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streetAddressNode = DomSearchHelper__s_getNode_2__hSO(StreetAddressData__sget_NAME(), l_taxNodeChildren)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_taxableStreetAddress = StreetAddress__new_1(l_streetAddressNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, l_country) = 0)
        If jt_0 Then
            jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getCountry_0(l_taxableStreetAddress)) = 0)
        EndIf
        jt_1 = jt_0
        If jt_1 Then
            jt_1 = (jm_compareTo_1__hS(l_country, jm_getCountry_0(l_taxableStreetAddress)) = 0)
        EndIf
        If jt_1 Then
            jt_2 = (l_state <> 0)
            If jt_2 Then
                jt_2 = (jm_getState_0(l_taxableStreetAddress) <> 0)
            EndIf
            jt_3 = jt_2
            If jt_3 Then
                jt_3 = (jm_compareTo_1__hS(l_state, jm_getState_0(l_taxableStreetAddress)) = 0)
            EndIf
            If jt_3 Then
                l_rateNode = DomSearchHelper__s_getNode_2__hSO(TaxData__sget_RATE(), l_taxNodeChildren)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_taxRate = DomNodeHelper__s_getTextNodeValue_1__hO(l_rateNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_taxRateFloat = Float__new_1(jd((jf(jm_floatValue_0(Float__new_1(l_taxRate))) * jf(1008981770))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return l_taxRateFloat
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Float__new_1(0)
    Return 0
    Return 0
End Function
Function SimpleStateTaxModule__m_isValid_2__pOO%(this%, p_streetAddress%, p_storeFrontInterface%)
    Local l_streetAddress%, l_storeFrontInterface%, l_fileAbPath%, l_data%, l_country%, l_rootNode%
    Local l_nodeList%, l_index%, jfirst_N74525%, l_node%, l_taxNodeChildren%, l_streetAddressNode%
    Local l_stringBuffer%, l_taxableStreetAddress%, l_stringValidationUtil%, jt_0%, jt_1%, jt_2%
    Local jt_3%, l_state%, jt_4%, l_e%
    l_streetAddress = p_streetAddress
    l_storeFrontInterface = p_storeFrontInterface
    Repeat
        SimpleStateTaxModule__uset_streetAddress(this, l_streetAddress)
        SimpleStateTaxModule__uset_storeFrontInterface(this, l_storeFrontInterface)
        l_fileAbPath = AbPath__new_2(jr_concat(jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getName_0(SimpleStateTaxModule__uget_storeFrontInterface(this))), SimpleStateTaxModule__uget_STATETAXPATH(this)), SimpleStateTaxModule__uget_STATETAXFILE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0())), l_fileAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        SimpleStateTaxModule__uset_document(this, DomDocumentHelper__s_create_1__hS(l_data))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAX(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(SimpleStateTaxModule__uget_logUtil(this), jr_concat(jr_str(jls_0737cdf06c77b5d3), XmlDocumentHelper__s_toString_1__hO(SimpleStateTaxModule__uget_document(this))), this, jgetf_IS_VALID(SimpleStateTaxModule__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_country = jm_getCountry_0(SimpleStateTaxModule__uget_streetAddress(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rootNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(SimpleStateTaxModule__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nodeList = jm_getElementsByTagName_1__hS(SimpleStateTaxModule__uget_document(this), TaxData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N74525 = 1
        Repeat
            If (Not jfirst_N74525) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74525 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_node = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_taxNodeChildren = jm_getChildNodes_0(l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_streetAddressNode = DomSearchHelper__s_getNode_2__hSO(StreetAddressData__sget_NAME(), l_taxNodeChildren)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAX(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_4785482568699075))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hU(l_stringBuffer, jm_getNodeName_0(l_streetAddressNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_fd76f8f0567c8829))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hU(l_stringBuffer, jm_getNodeValue_0(l_streetAddressNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_d90b75ffef88b2bc))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hU(l_stringBuffer, jm_getLength_0(jm_getChildNodes_0(l_streetAddressNode)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(SimpleStateTaxModule__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(SimpleStateTaxModule__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_taxableStreetAddress = StreetAddress__new_1(l_streetAddressNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, l_country) = 0)
            If jt_0 Then
                jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getCountry_0(l_taxableStreetAddress)) = 0)
            EndIf
            jt_1 = jt_0
            If jt_1 Then
                jt_1 = (jm_compareTo_1__hS(jm_getCountry_0(l_taxableStreetAddress), SimpleStateTaxModule__uget_ALL(this)) = 0)
            EndIf
            If jt_1 Then
                Return 1
            EndIf
            jt_2 = (jm_isEmpty_1__hS(l_stringValidationUtil, l_country) = 0)
            If jt_2 Then
                jt_2 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getCountry_0(l_taxableStreetAddress)) = 0)
            EndIf
            jt_3 = jt_2
            If jt_3 Then
                jt_3 = (jm_compareTo_1__hS(l_country, jm_getCountry_0(l_taxableStreetAddress)) = 0)
            EndIf
            If jt_3 Then
                l_state = jm_getState_0(SimpleStateTaxModule__uget_streetAddress(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_state <> 0) Then
                    Return 1
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
        Exit
    Forever
    jt_4 = (jexc <> 0)
    If jt_4 Then
        jt_4 = (jr_catch(jcid_Exception))
    EndIf
    If jt_4 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(SimpleStateTaxModule__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(SimpleStateTaxModule__uget_commonStrings(this)), l_e)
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
; jstr jls_0737cdf06c77b5d3 "Tax Doc: "
; jstr jls_396174ffd63d7ed0 "getTaxRate"
; jstr jls_4785482568699075 "StreetAddress Node: "
; jstr jls_645e911caaca99b4 "stateTaxation.xml"
; jstr jls_8dcba5ba3259b0d3 "/generic/taxes/"
; jstr jls_d90b75ffef88b2bc " Number Of Children: "
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"
; jstr jls_fd76f8f0567c8829 " Value: "

