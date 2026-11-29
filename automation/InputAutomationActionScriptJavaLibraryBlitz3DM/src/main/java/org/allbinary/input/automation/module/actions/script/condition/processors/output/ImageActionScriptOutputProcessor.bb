; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ImageActionScriptOutputProcessor extends Object
; jfield ImageActionScriptOutputProcessor logUtil
Global ImageActionScriptOutputProcessor__sinit% = 0
Function ImageActionScriptOutputProcessor__clinit%()
    If (ImageActionScriptOutputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputProcessor__initFields%(this%)
    ImageActionScriptOutputProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputProcessor__new_0%()
    Local this%
    ImageActionScriptOutputProcessor__clinit()
    this = jnew(jcid_ImageActionScriptOutputProcessor, jsize_ImageActionScriptOutputProcessor)
    ImageActionScriptOutputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputProcessor__s_process_2__pOO%(p_imageActionScriptOutputInterface%, p_frame%)
    Local l_imageActionScriptOutputInterface%, l_frame%, l_logUtil%, l_commonStrings%, l_imageTypes%
    Local l_vector%, l_size%, l_index%, jfirst_N68658%, l_imageType%, l_imageIOInterface%
    ImageActionScriptOutputProcessor__clinit()
    l_imageActionScriptOutputInterface = p_imageActionScriptOutputInterface
    l_frame = p_frame
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jr_concat(jr_str(jls_3fc740ad819b6ddf), jm_toString_0(l_imageActionScriptOutputInterface)), jr_str(jls_eb90757d982b166a), jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageTypes = jm_getImageTypes_0(l_imageActionScriptOutputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getVector_0(l_imageTypes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68658 = 1
    Repeat
        If (Not jfirst_N68658) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68658 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_imageType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageIOInterface = InputImageIOInterfaceFactory__s_getInstance_1__hO(l_imageType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_save_1__hO(l_imageIOInterface, l_frame)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3fc740ad819b6ddf "Start - Processing at: "
; jstr jls_eb90757d982b166a "ImageActionScriptOutputProcessor"

