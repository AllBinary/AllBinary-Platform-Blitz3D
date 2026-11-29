; jpackage views.admin.customizers
; jclass CustomizersView extends HttpStoreComponentView implements DomNodeInterface
; jfield CustomizersView logUtil commonStrings customizersVector
Global CustomizersView__sinit% = 0
Function CustomizersView__clinit%()
    If (CustomizersView__sinit <> 0) Then
        Return 0
    EndIf
    CustomizersView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function CustomizersView__initFields%(this%)
    CustomizersView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomizersView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizersView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomizersView__initFields(this)
    CustomizersView__uset_customizersVector(this, jm_getNames_1__hS(TransformInfoEntityBuilder__s_getInstance_0(), jm_getStoreName_0(jm_getWeblisketSession_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizersView__new_1%(p_transformInfoInterface%)
    Local this%
    CustomizersView__clinit()
    this = jnew(jcid_CustomizersView, jsize_CustomizersView)
    CustomizersView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomizersView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_unsortedCustomizerViewVector%, l_size%, l_index%, jfirst_N73153%
    Local l_viewName%, jt_0%, jt_1%, jt_2%, l_objectArray%, jfirst_N73675%, l_viewNameNode%
    Local jt_3%, l_e%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, TransformTemplateCustomizersData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_unsortedCustomizerViewVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(CustomizersView__uget_customizersVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73153 = 1
        Repeat
            If (Not jfirst_N73153) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73153 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_viewName = jm_get_1__hI(CustomizersView__uget_customizersVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_indexOf_1__hS(l_viewName, CustomizerTransformInfoData__sget_NAME()) > 0)
            If jt_0 Then
                jt_0 = (jm_indexOf_1__hS(l_viewName, GLOBALS2__sget_EDIT()) > 0)
            EndIf
            jt_1 = jt_0
            If jt_1 Then
                jt_1 = (jm_indexOf_1__hS(l_viewName, jgetf_VIEWNAMEKEY(BodyData__s_getInstance_0())) > 0)
            EndIf
            jt_2 = jt_1
            If jt_2 Then
                jt_2 = (jm_indexOf_1__hS(l_viewName, jgetf_VIEWNAMEKEY(TitleData__s_getInstance_0())) > 0)
            EndIf
            If jt_2 Then
                jm_add_1__hS(l_unsortedCustomizerViewVector, l_viewName)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_objectArray = jm_toArray_0(l_unsortedCustomizerViewVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        Arrays__s_sort_2__hAO(l_objectArray, StringComparator__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73675 = 1
        Repeat
            If (Not jfirst_N73675) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73675 = 0
            If (Not (l_index < jr_alen(l_objectArray))) Then
                Exit
            EndIf
            l_viewName = jr_aget(l_objectArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_viewNameNode = ModDomHelper__s_createNameValueNodes_4__hOSSS(l_document, TransformTemplateCustomizerData__sget_NAME(), l_viewName, jm_getPageNameHack_2__hSS(TransformTemplateCustomizerUtil__s_getInstance_0(), l_viewName, jm_getStoreName_0(jm_getWeblisketSession_0(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_node, l_viewNameNode)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CustomizersView__uget_logUtil(this), jgetf_FAILURE(CustomizersView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function CustomizersView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizersView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CustomizersView__uget_logUtil(this), jgetf_EXCEPTION(CustomizersView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

