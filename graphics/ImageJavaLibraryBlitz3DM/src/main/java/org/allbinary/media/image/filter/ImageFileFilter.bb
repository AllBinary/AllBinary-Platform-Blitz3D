; jpackage org.allbinary.media.image.filter
; jclass ImageFileFilter extends FileFilter
Global ImageFileFilter__sinit% = 0
Function ImageFileFilter__clinit%()
    If (ImageFileFilter__sinit <> 0) Then
        Return 0
    EndIf
    ImageFileFilter__sinit = 1
    FileFilter__clinit()
    Return 0
    Return 0
End Function
Function ImageFileFilter__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageFileFilter__init_0%(this%)
    FileFilter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageFileFilter__initFields(this)
    Return 0
End Function
Function ImageFileFilter__new_0%()
    Local this%
    ImageFileFilter__clinit()
    this = jnew(jcid_ImageFileFilter, jsize_ImageFileFilter)
    ImageFileFilter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageFileFilter__m_accept_1__pO%(this%, p_f%)
    Local l_f%, l_s%, l_i%, jt_0%, l_ext%, jt_1%
    l_f = p_f
    If (jm_isDirectory_0(l_f) <> 0) Then
        Return 1
    EndIf
    l_s = jm_getName_0(l_f)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = String__m_lastIndexOfChar_1(l_s, 46)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_i > 0)
    If jt_0 Then
        jt_0 = (l_i < (jm_length_0(l_s) - 1))
    EndIf
    If jt_0 Then
        l_ext = jm_toLowerCase_0(jm_substring_1__hI(l_s, (l_i + 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_1 = (jm_equals_1__hS(l_ext, jr_str(jls_c36bbd258b7ee694)) <> 0)
        If Not jt_1 Then
            jt_1 = (jm_equals_1__hS(l_ext, jr_str(jls_ab4f3ccba74857c5)) <> 0)
        EndIf
        If jt_1 Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ImageFileFilter__m_getDescription_0%(this%)
    Return jr_str(jls_b5bbb85019cd4eb5)
    Return 0
    Return 0
End Function
; jstr jls_ab4f3ccba74857c5 "jpeg"
; jstr jls_b5bbb85019cd4eb5 "Accepts .jpg and .jpeg files"
; jstr jls_c36bbd258b7ee694 "jpg"

