; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass SavedCaptureGenericProfileDataWorkerType extends GenericProfileDataWorkerType
; jfield SavedCaptureGenericProfileDataWorkerType path lastFrame
Global SavedCaptureGenericProfileDataWorkerType__sinit% = 0
Global SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE% = 0
Function SavedCaptureGenericProfileDataWorkerType__sget_SAVED_CAPTURE%()
    SavedCaptureGenericProfileDataWorkerType__clinit()
    Return SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__sset_SAVED_CAPTURE%(v%)
    SavedCaptureGenericProfileDataWorkerType__clinit()
    SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE = v
    Return v
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__clinit%()
    If (SavedCaptureGenericProfileDataWorkerType__sinit <> 0) Then
        Return 0
    EndIf
    SavedCaptureGenericProfileDataWorkerType__sinit = 1
    GenericProfileDataWorkerType__clinit()
    SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE = SavedCaptureGenericProfileDataWorkerType__new_3(jr_concat(jr_str(jls_5e38a158c3284a70), jm_getName_0(InputImageType__sget_CAPTURE())), jr_str(jls_3276bd4c6f9e72cf), 100)
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__initFields%(this%)
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__init_3%(this%, p_name%, p_path%, p_lastFrame%)
    Local l_name%, l_path%, l_lastFrame%
    l_name = p_name
    l_path = p_path
    l_lastFrame = p_lastFrame
    GenericProfileDataWorkerType__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SavedCaptureGenericProfileDataWorkerType__initFields(this)
    jm_setPath_1__hS(this, l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLastFrame_1__hI(this, l_lastFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__new_3%(p_name%, p_path%, p_lastFrame%)
    Local this%
    SavedCaptureGenericProfileDataWorkerType__clinit()
    this = jnew(jcid_SavedCaptureGenericProfileDataWorkerType, jsize_SavedCaptureGenericProfileDataWorkerType)
    SavedCaptureGenericProfileDataWorkerType__init_3(this, p_name, p_path, p_lastFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__m_getPath_0%(this%)
    Return SavedCaptureGenericProfileDataWorkerType__uget_path(this)
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__m_setPath_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    SavedCaptureGenericProfileDataWorkerType__uset_path(this, l_path)
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__m_getLastFrame_0%(this%)
    Return SavedCaptureGenericProfileDataWorkerType__uget_lastFrame(this)
    Return 0
    Return 0
End Function
Function SavedCaptureGenericProfileDataWorkerType__m_setLastFrame_1__pI%(this%, p_lastFrame%)
    Local l_lastFrame%
    l_lastFrame = p_lastFrame
    SavedCaptureGenericProfileDataWorkerType__uset_lastFrame(this, l_lastFrame)
    Return 0
    Return 0
End Function
; jstr jls_3276bd4c6f9e72cf "c:\share\captures\2\"
; jstr jls_5e38a158c3284a70 "Saved "

