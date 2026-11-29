; jpackage tags.generic.advertisement
; jclass AdvertisementTag extends StoreValidationTransformTag
Global AdvertisementTag__sinit% = 0
Function AdvertisementTag__clinit%()
    If (AdvertisementTag__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementTag__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementTag__new_0%()
    Local this%
    AdvertisementTag__clinit()
    this = jnew(jcid_AdvertisementTag, jsize_AdvertisementTag)
    AdvertisementTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_setName_1__hS(this, jr_str(jls_cf79501eca2ee290))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_73d62583d71af78c))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return StoreValidationTransformTag__m_doStartTag_0(this)
        EndIf
        jthrow(Exception__new_1(jr_str(jls_9dc8fcc0780ca77c)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(AdvertisementTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AdvertisementTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_73d62583d71af78c "views.generic.advertisement.ValidationView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_cf79501eca2ee290 "Basic Ad View"

