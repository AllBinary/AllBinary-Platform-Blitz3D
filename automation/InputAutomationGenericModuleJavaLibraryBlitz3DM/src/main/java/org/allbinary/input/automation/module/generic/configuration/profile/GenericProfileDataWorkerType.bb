; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfileDataWorkerType extends Object implements GenericProfileDataWorkerTypeInterface
; jfield GenericProfileDataWorkerType name
Global GenericProfileDataWorkerType__sinit% = 0
Global GenericProfileDataWorkerType__sv_hashMap% = 0
Function GenericProfileDataWorkerType__sget_hashMap%()
    GenericProfileDataWorkerType__clinit()
    Return GenericProfileDataWorkerType__sv_hashMap
    Return 0
End Function
Function GenericProfileDataWorkerType__sset_hashMap%(v%)
    GenericProfileDataWorkerType__clinit()
    GenericProfileDataWorkerType__sv_hashMap = v
    Return v
    Return 0
End Function
Global GenericProfileDataWorkerType__sv_SAVED_CAPTURE% = 0
Function GenericProfileDataWorkerType__sget_SAVED_CAPTURE%()
    GenericProfileDataWorkerType__clinit()
    Return GenericProfileDataWorkerType__sv_SAVED_CAPTURE
    Return 0
End Function
Function GenericProfileDataWorkerType__sset_SAVED_CAPTURE%(v%)
    GenericProfileDataWorkerType__clinit()
    GenericProfileDataWorkerType__sv_SAVED_CAPTURE = v
    Return v
    Return 0
End Function
Global GenericProfileDataWorkerType__sv_SCREEN_CAPTURE% = 0
Function GenericProfileDataWorkerType__sget_SCREEN_CAPTURE%()
    GenericProfileDataWorkerType__clinit()
    Return GenericProfileDataWorkerType__sv_SCREEN_CAPTURE
    Return 0
End Function
Function GenericProfileDataWorkerType__sset_SCREEN_CAPTURE%(v%)
    GenericProfileDataWorkerType__clinit()
    GenericProfileDataWorkerType__sv_SCREEN_CAPTURE = v
    Return v
    Return 0
End Function
Global GenericProfileDataWorkerType__sv_COMPARISON% = 0
Function GenericProfileDataWorkerType__sget_COMPARISON%()
    GenericProfileDataWorkerType__clinit()
    Return GenericProfileDataWorkerType__sv_COMPARISON
    Return 0
End Function
Function GenericProfileDataWorkerType__sset_COMPARISON%(v%)
    GenericProfileDataWorkerType__clinit()
    GenericProfileDataWorkerType__sv_COMPARISON = v
    Return v
    Return 0
End Function
Global GenericProfileDataWorkerType__sv_MOTION% = 0
Function GenericProfileDataWorkerType__sget_MOTION%()
    GenericProfileDataWorkerType__clinit()
    Return GenericProfileDataWorkerType__sv_MOTION
    Return 0
End Function
Function GenericProfileDataWorkerType__sset_MOTION%(v%)
    GenericProfileDataWorkerType__clinit()
    GenericProfileDataWorkerType__sv_MOTION = v
    Return v
    Return 0
End Function
Function GenericProfileDataWorkerType__clinit%()
    If (GenericProfileDataWorkerType__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileDataWorkerType__sinit = 1
    Object__clinit()
    GenericProfileDataWorkerType__sv_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    GenericProfileDataWorkerType__sv_SAVED_CAPTURE = SavedCaptureGenericProfileDataWorkerType__sget_SAVED_CAPTURE()
    GenericProfileDataWorkerType__sv_SCREEN_CAPTURE = GenericProfileDataWorkerType__new_1(jr_concat(jr_str(jls_8752fcf74239b9a7), jm_getName_0(InputImageType__sget_CAPTURE())))
    GenericProfileDataWorkerType__sv_COMPARISON = GenericProfileDataWorkerType__new_1(jm_getName_0(InputImageType__sget_COMPARISON()))
    GenericProfileDataWorkerType__sv_MOTION = GenericProfileDataWorkerType__new_1(jm_getName_0(InputImageType__sget_MOTION()))
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileDataWorkerType__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(GenericProfileDataWorkerType__sget_hashMap(), jm_getName_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__new_1%(p_name%)
    Local this%
    GenericProfileDataWorkerType__clinit()
    this = jnew(jcid_GenericProfileDataWorkerType, jsize_GenericProfileDataWorkerType)
    GenericProfileDataWorkerType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileDataWorkerType__m_getName_0%(this%)
    Return GenericProfileDataWorkerType__uget_name(this)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GenericProfileDataWorkerType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createTextNode_3__hOSS(l_document, GenericProfileDataWorkerData__sget_NAME(), GenericProfileDataWorkerType__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_6530fddddb5174e4), jm_getName_0(this))
    Return 0
    Return 0
End Function
Function GenericProfileDataWorkerType__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_name%
    GenericProfileDataWorkerType__clinit()
    l_node = p_node
    l_name = DomNodeHelper__s_getTextNodeValue_1__hO(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_1__hS(GenericProfileDataWorkerType__sget_hashMap(), l_name)
    Return 0
    Return 0
End Function
; jstr jls_6530fddddb5174e4 "GenericProfileDataWorkerType: "
; jstr jls_8752fcf74239b9a7 "Screen "

