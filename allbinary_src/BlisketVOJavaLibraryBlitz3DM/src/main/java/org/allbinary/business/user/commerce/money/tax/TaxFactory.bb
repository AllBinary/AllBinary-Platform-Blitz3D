; jpackage org.allbinary.business.user.commerce.money.tax
; jclass TaxFactory extends Object
; jfield TaxFactory logUtil commonStrings TAXATIONFILENAME
Global TaxFactory__sinit% = 0
Global TaxFactory__sv_instance% = 0
Function TaxFactory__sget_instance%()
    TaxFactory__clinit()
    Return TaxFactory__sv_instance
    Return 0
End Function
Function TaxFactory__sset_instance%(v%)
    TaxFactory__clinit()
    TaxFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TaxFactory__clinit%()
    If (TaxFactory__sinit <> 0) Then
        Return 0
    EndIf
    TaxFactory__sinit = 1
    Object__clinit()
    TaxFactory__sv_instance = TaxFactory__new_0()
    Return 0
    Return 0
End Function
Function TaxFactory__initFields%(this%)
    TaxFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxFactory__uset_TAXATIONFILENAME(this, jr_str(jls_48028f18f34b543e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TaxFactory__s_getInstance_0%()
    TaxFactory__clinit()
    Return TaxFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TaxFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TaxFactory__new_0%()
    Local this%
    TaxFactory__clinit()
    this = jnew(jcid_TaxFactory, jsize_TaxFactory)
    TaxFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TaxFactory__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_storeFrontInterface%)
    Local l_abeClientInformation%, l_storeFrontInterface%, l_stringBuffer%, l_abPath%, l_transformInfoObjectConfigData%
    Local l_data%, l_document%, l_taxNameNodeList%, l_index%, jfirst_N73078%, l_node%, l_nodeList%
    Local l_classNameNode%, l_className%
    l_abeClientInformation = p_abeClientInformation
    l_storeFrontInterface = p_storeFrontInterface
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3d517f8924ac7fd0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a9bb50547acd911a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPath = AbPath__new_2(jm_toString_0(l_stringBuffer), TaxFactory__uget_TAXATIONFILENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformInfoObjectConfigData = TransformInfoObjectConfigData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(l_transformInfoObjectConfigData), jgetf_ENCRYPTED_EXTENSION(l_transformInfoObjectConfigData)), l_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_taxNameNodeList = jm_getElementsByTagName_1__hS(l_document, TaxData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73078 = 1
    Repeat
        If (Not jfirst_N73078) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73078 = 0
        If (Not (l_index < jm_getLength_0(l_taxNameNodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_taxNameNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nodeList = jm_getChildNodes_0(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nodeList <> 0) Then
            l_classNameNode = DomSearchHelper__s_getNode_2__hSO(DynamicObjectData__sget_NAME(), l_nodeList)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_classNameNode <> 0) Then
                l_className = DomNodeHelper__s_getTextNodeValue_1__hO(l_classNameNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jm_getInstance_2__hOS(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_className)
            Else
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAX(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(TaxFactory__uget_logUtil(this), jr_str(jls_b0db24fbc33425b2), this, jgetf_GET_INSTANCE(TaxFactory__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAX(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(TaxFactory__uget_logUtil(this), jr_str(jls_3eaf3aac74d5a588), this, jgetf_GET_INSTANCE(TaxFactory__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleStateTaxModule__new_0()
    Return 0
    Return 0
End Function
; jstr jls_3d517f8924ac7fd0 "generic"
; jstr jls_3eaf3aac74d5a588 "Tax Name Node Node Children"
; jstr jls_48028f18f34b543e "taxationMethod.xml"
; jstr jls_a9bb50547acd911a "taxes"
; jstr jls_b0db24fbc33425b2 "Class Node Null"

