; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ImageTypes extends Object
; jfield ImageTypes vector
Global ImageTypes__sinit% = 0
Function ImageTypes__clinit%()
    If (ImageTypes__sinit <> 0) Then
        Return 0
    EndIf
    ImageTypes__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageTypes__initFields%(this%)
    ImageTypes__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageTypes__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypes__initFields(this)
    Return 0
    Return 0
End Function
Function ImageTypes__new_0%()
    Local this%
    ImageTypes__clinit()
    this = jnew(jcid_ImageTypes, jsize_ImageTypes)
    ImageTypes__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageTypes__init_1%(this%, p_node%)
    Local l_node%, l_nodeList%, l_index%, jfirst_N68504%, l_childNode%, l_nextImageTypeString%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypes__initFields(this)
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68504 = 1
    Repeat
        If (Not jfirst_N68504) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68504 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_childNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ImageActionScriptOutputData__sget_TYPE()) = 0) Then
            l_nextImageTypeString = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(jm_getVector_0(this), InputImageType__s_getInstance_1__hS(l_nextImageTypeString))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_a2dd27ecba749029)))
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
Function ImageTypes__new_1%(p_node%)
    Local this%
    ImageTypes__clinit()
    this = jnew(jcid_ImageTypes, jsize_ImageTypes)
    ImageTypes__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageTypes__s_valueOf_1__pA%(p_anyType%)
    Local l_anyType%, l_imageTypes%, l_index%, jfirst_N68932%, l_imageType%
    ImageTypes__clinit()
    l_anyType = p_anyType
    l_imageTypes = ImageTypes__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68932 = 1
    Repeat
        If (Not jfirst_N68932) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68932 = 0
        If (Not (l_index < jr_alen(l_anyType))) Then
            Exit
        EndIf
        l_imageType = InputImageType__s_getInstance_1__hO(jr_aget(l_anyType, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getVector_0(l_imageTypes), l_imageType)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageTypes
    Return 0
    Return 0
End Function
Function ImageTypes__m_getVector_0%(this%)
    Return ImageTypes__uget_vector(this)
    Return 0
    Return 0
End Function
Function ImageTypes__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_newNode%, l_size%, l_index%, jfirst_N69369%, l_imageType%
    l_document = p_document
    l_newNode = jm_createElement_1__hS(l_document, ImageActionScriptOutputData__sget_TYPES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(ImageTypes__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69369 = 1
    Repeat
        If (Not jfirst_N69369) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69369 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_imageType = jm_get_1__hI(ImageTypes__uget_vector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_newNode, ModDomHelper__s_createTextNode_3__hOSS(l_document, ImageActionScriptOutputData__sget_TYPE(), jm_getName_0(l_imageType)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newNode
    Return 0
    Return 0
End Function
Function ImageTypes__m_toString_0%(this%)
    Local l_stringBuffer%, l_size%, l_index%, jfirst_N69789%, l_imageType%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f48c39dce77deec3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(ImageTypes__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69789 = 1
    Repeat
        If (Not jfirst_N69789) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69789 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_imageType = jm_get_1__hI(ImageTypes__uget_vector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_imageType))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < (l_size - 1)) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_fc763cb31e9938f3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_a2dd27ecba749029 "ImageTypes Unknown Node"
; jstr jls_f48c39dce77deec3 "ImageTypes: "
; jstr jls_fc763cb31e9938f3 ", "

