; jpackage org.allbinary.business.user.commerce.shipping
; jclass ShippingMethodsFactory extends Object
; jfield ShippingMethodsFactory defaultShippingMethodInterface document shippingVector
Global ShippingMethodsFactory__sinit% = 0
Global ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING% = 0
Function ShippingMethodsFactory__sget_SHIPPINGMETHODSFILEPATHSTRING%()
    ShippingMethodsFactory__clinit()
    Return ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING
    Return 0
End Function
Function ShippingMethodsFactory__sset_SHIPPINGMETHODSFILEPATHSTRING%(v%)
    ShippingMethodsFactory__clinit()
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING = v
    Return v
    Return 0
End Function
Global ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME% = 0
Function ShippingMethodsFactory__sget_SHIPPINGMETHODSFILENAME%()
    ShippingMethodsFactory__clinit()
    Return ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME
    Return 0
End Function
Function ShippingMethodsFactory__sset_SHIPPINGMETHODSFILENAME%(v%)
    ShippingMethodsFactory__clinit()
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME = v
    Return v
    Return 0
End Function
Function ShippingMethodsFactory__clinit%()
    Local l_stringBuffer%, l_sep%
    If (ShippingMethodsFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__sinit = 1
    Object__clinit()
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sep = jgetf_SEPARATOR(AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3d517f8924ac7fd0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_31211b6813083b13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__uset_SHIPPINGMETHODSFILEPATHSTRING(0, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME = jr_str(jls_10be14df68bf5dfd)
    Return 0
    Return 0
End Function
Function ShippingMethodsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingMethodsFactory__init_2%(this%, p_abeClientInformation%, p_storeFrontInterface%)
    Local l_abeClientInformation%, l_storeFrontInterface%, l_stringBuffer%, l_sep%, l_abPath%
    Local l_data%, l_nodeList%, l_index%, jfirst_N72554%, l_node%, l_shippingMethodNodeChildren%
    Local l_shippingMethodNameNode%, l_classNameNode%, l_shippingMethodClassName%, l_shippingMethodInterface%
    Local l_defaultShippingMethodNameNode%, l_defaultShippingMethodNameNodeValue%, jt_0%
    l_abeClientInformation = p_abeClientInformation
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sep = jgetf_SEPARATOR(AbPathData__s_getInstance_0())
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
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingMethodsFactory__sget_SHIPPINGMETHODSFILEPATHSTRING())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPath = AbPath__new_2(jm_toString_0(l_stringBuffer), ShippingMethodsFactory__uget_SHIPPINGMETHODSFILENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0())), l_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__uset_document(this, DomDocumentHelper__s_create_1__hS(l_data))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodsFactory__uset_shippingVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getElementsByTagName_1__hS(ShippingMethodsFactory__uget_document(this), ShippingMethodsData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72554 = 1
    Repeat
        If (Not jfirst_N72554) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72554 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingMethodNodeChildren = jm_getChildNodes_0(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingMethodNameNode = DomSearchHelper__s_getNode_2__hSO(ShippingMethodData__sget_NAME(), l_shippingMethodNodeChildren)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classNameNode = DomSearchHelper__s_getNode_2__hSU(DynamicObjectData__sget_NAME(), jm_getChildNodes_0(l_shippingMethodNameNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingMethodClassName = DomNodeHelper__s_getTextNodeValue_1__hO(l_classNameNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_shippingMethodInterface = jm_getInstance_2__hOS(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_shippingMethodClassName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ShippingMethodsFactory__uget_shippingVector(this), l_shippingMethodInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_defaultShippingMethodNameNode = DomSearchHelper__s_getNode_2__hSU(ShippingMethodData__sget_DEFAULT(), jm_getChildNodes_0(l_shippingMethodNameNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_defaultShippingMethodNameNodeValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_defaultShippingMethodNameNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_defaultShippingMethodNameNodeValue <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_defaultShippingMethodNameNodeValue, ShippingMethodData__sget_DEFAULT()) = 0)
        EndIf
        If jt_0 Then
            ShippingMethodsFactory__uset_defaultShippingMethodInterface(this, l_shippingMethodInterface)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(ShippingMethodsFactory__uget_shippingVector(this)) < 1) Then
        ShippingMethodsFactory__uset_defaultShippingMethodInterface(this, BasicWeightShippingModuleView__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(ShippingMethodsFactory__uget_shippingVector(this), ShippingMethodsFactory__uget_defaultShippingMethodInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(ShippingMethodsFactory__uget_shippingVector(this), NoShippingModuleView__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethodsFactory__new_2%(p_abeClientInformation%, p_storeFrontInterface%)
    Local this%
    ShippingMethodsFactory__clinit()
    this = jnew(jcid_ShippingMethodsFactory, jsize_ShippingMethodsFactory)
    ShippingMethodsFactory__init_2(this, p_abeClientInformation, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingMethodsFactory__m_getInstance_0%(this%)
    Return ShippingMethodsFactory__uget_shippingVector(this)
    Return 0
    Return 0
End Function
Function ShippingMethodsFactory__m_getDefaultInstance_0%(this%)
    Return ShippingMethodsFactory__uget_defaultShippingMethodInterface(this)
    Return 0
    Return 0
End Function
; jstr jls_10be14df68bf5dfd "shippingMethods.xml"
; jstr jls_31211b6813083b13 "shipping"
; jstr jls_3d517f8924ac7fd0 "generic"

