; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ImageActionScriptOutput extends BasicProfileActionScriptOutput implements ImageActionScriptOutputInterface
; jfield ImageActionScriptOutput logUtil saved display imageTypes actionScriptOutputJPanel
Global ImageActionScriptOutput__sinit% = 0
Global ImageActionScriptOutput__sv_NAME% = 0
Function ImageActionScriptOutput__sget_NAME%()
    ImageActionScriptOutput__clinit()
    Return ImageActionScriptOutput__sv_NAME
    Return 0
End Function
Function ImageActionScriptOutput__sset_NAME%(v%)
    ImageActionScriptOutput__clinit()
    ImageActionScriptOutput__sv_NAME = v
    Return v
    Return 0
End Function
Function ImageActionScriptOutput__clinit%()
    If (ImageActionScriptOutput__sinit <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__sinit = 1
    BasicProfileActionScriptOutput__clinit()
    ImageActionScriptOutput__sv_NAME = jr_str(jls_142c660348d3a028)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__initFields%(this%)
    ImageActionScriptOutput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__uset_saved(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__uset_display(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_index%, jfirst_N70459%, l_childNode%, l_booleanString%
    l_node = p_node
    BasicProfileActionScriptOutput__init_2(this, ImageActionScriptOutput__uget_NAME(this), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__initFields(this)
    jm_putF_3__hSOS(ImageActionScriptOutput__uget_logUtil(this), jgetf_START(ImageActionScriptOutput__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ImageActionScriptOutput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(ImageActionScriptOutputData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70459 = 1
        Repeat
            If (Not jfirst_N70459) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70459 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ImageActionScriptOutputData__sget_SAVE()) = 0) Then
                l_booleanString = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setSaved_1__hZ(this, jm_booleanValue_0(Boolean__new_1(l_booleanString)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ImageActionScriptOutputData__sget_DISPLAY()) = 0) Then
                l_booleanString = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setSaved_1__hZ(this, jm_booleanValue_0(Boolean__new_1(l_booleanString)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ImageActionScriptOutputData__sget_TYPES()) = 0) Then
                jm_setImageTypes_1__hO(this, ImageTypes__new_1(l_childNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_db55e13ee315f3a1)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_3bbfb98aa69d2b6c)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setAllowsChildren_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__uset_actionScriptOutputJPanel(this, ImageActionScriptOutputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__new_1%(p_node%)
    Local this%
    ImageActionScriptOutput__clinit()
    this = jnew(jcid_ImageActionScriptOutput, jsize_ImageActionScriptOutput)
    ImageActionScriptOutput__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutput__init_0%(this%)
    BasicProfileActionScriptOutput__init_1(this, ImageActionScriptOutput__uget_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__initFields(this)
    jm_setImageTypes_1__hO(this, ImageTypes__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAllowsChildren_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutput__uset_actionScriptOutputJPanel(this, ImageActionScriptOutputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__new_0%()
    Local this%
    ImageActionScriptOutput__clinit()
    this = jnew(jcid_ImageActionScriptOutput, jsize_ImageActionScriptOutput)
    ImageActionScriptOutput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutput__m_getActionScriptOutputJPanel_0%(this%)
    Return ImageActionScriptOutput__uget_actionScriptOutputJPanel(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ImageActionScriptOutputData__sget_DISPLAY(), jr_strOfBool(jm_isDisplay_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ImageActionScriptOutputData__sget_SAVE(), jr_strOfBool(jm_isSaved_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImageActionScriptOutput__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_newNode%
    l_document = p_document
    l_node = BasicProfileActionScriptOutput__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newNode = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, ImageActionScriptOutputData__sget_NAME(), jm_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_newNode, jm_toXmlNode_1__hO(jm_getImageTypes_0(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_newNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_process_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    ImageActionScriptOutputProcessor__s_process_2__hOO(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getCapturedImageActionJDialog_0(ImageActionScriptOutput__uget_actionScriptOutputJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_isSaved_0%(this%)
    Return ImageActionScriptOutput__uget_saved(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_setSaved_1__pZ%(this%, p_saved%)
    Local l_saved%
    l_saved = p_saved
    ImageActionScriptOutput__uset_saved(this, l_saved)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_isDisplay_0%(this%)
    Return ImageActionScriptOutput__uget_display(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_setDisplay_1__pZ%(this%, p_display%)
    Local l_display%
    l_display = p_display
    ImageActionScriptOutput__uset_display(this, l_display)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_future_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b540a82dfaaa3beb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isSaved_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5ce1f825a8aa278e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isDisplay_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7215ee9c7d9dc229))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getImageTypes_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_log_0%(this%)
    jm_putF_3__hOOS(ImageActionScriptOutput__uget_logUtil(this), jm_future_toString_0(this), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_getImageTypes_0%(this%)
    Return ImageActionScriptOutput__uget_imageTypes(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutput__m_setImageTypes_1__pO%(this%, p_imageTypes%)
    Local l_imageTypes%
    l_imageTypes = p_imageTypes
    ImageActionScriptOutput__uset_imageTypes(this, l_imageTypes)
    Return 0
    Return 0
End Function
; jstr jls_142c660348d3a028 "Captures"
; jstr jls_3bbfb98aa69d2b6c "Action Script Output Node Null"
; jstr jls_5ce1f825a8aa278e " Is Display: "
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_b540a82dfaaa3beb " Is Save: "
; jstr jls_db55e13ee315f3a1 "Action Script Output Unknown Node"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"

