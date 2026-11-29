; jpackage tags.admin.customizers
; jclass ViewCustomizersTag extends StoreValidationTransformTag
Global ViewCustomizersTag__sinit% = 0
Function ViewCustomizersTag__clinit%()
    If (ViewCustomizersTag__sinit <> 0) Then
        Return 0
    EndIf
    ViewCustomizersTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function ViewCustomizersTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewCustomizersTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewCustomizersTag__initFields(this)
    Return 0
    Return 0
End Function
Function ViewCustomizersTag__new_0%()
    Local this%
    ViewCustomizersTag__clinit()
    this = jnew(jcid_ViewCustomizersTag, jsize_ViewCustomizersTag)
    ViewCustomizersTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewCustomizersTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_setName_1__hS(this, jr_str(jls_8d993ec1da71191d))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_da91c7345a2fc210))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreValidationTransformTag__m_doStartTag_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(ViewCustomizersTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ViewCustomizersTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8d993ec1da71191d "Add Validation Customizers View"
; jstr jls_da91c7345a2fc210 "views.admin.customizers.CustomizersValidationView"

