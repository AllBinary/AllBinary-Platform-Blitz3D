; jpackage org.allbinary.logic.communication.smtp
; jclass EmailData extends Object
Global EmailData__sinit% = 0
Global EmailData__sv_SERVER% = 0
Function EmailData__sget_SERVER%()
    EmailData__clinit()
    Return EmailData__sv_SERVER
    Return 0
End Function
Function EmailData__sset_SERVER%(v%)
    EmailData__clinit()
    EmailData__sv_SERVER = v
    Return v
    Return 0
End Function
Global EmailData__sv_NAME% = 0
Function EmailData__sget_NAME%()
    EmailData__clinit()
    Return EmailData__sv_NAME
    Return 0
End Function
Function EmailData__sset_NAME%(v%)
    EmailData__clinit()
    EmailData__sv_NAME = v
    Return v
    Return 0
End Function
Global EmailData__sv_FROM% = 0
Function EmailData__sget_FROM%()
    EmailData__clinit()
    Return EmailData__sv_FROM
    Return 0
End Function
Function EmailData__sset_FROM%(v%)
    EmailData__clinit()
    EmailData__sv_FROM = v
    Return v
    Return 0
End Function
Global EmailData__sv_TO% = 0
Function EmailData__sget_TO%()
    EmailData__clinit()
    Return EmailData__sv_TO
    Return 0
End Function
Function EmailData__sset_TO%(v%)
    EmailData__clinit()
    EmailData__sv_TO = v
    Return v
    Return 0
End Function
Global EmailData__sv_CC% = 0
Function EmailData__sget_CC%()
    EmailData__clinit()
    Return EmailData__sv_CC
    Return 0
End Function
Function EmailData__sset_CC%(v%)
    EmailData__clinit()
    EmailData__sv_CC = v
    Return v
    Return 0
End Function
Global EmailData__sv_BCC% = 0
Function EmailData__sget_BCC%()
    EmailData__clinit()
    Return EmailData__sv_BCC
    Return 0
End Function
Function EmailData__sset_BCC%(v%)
    EmailData__clinit()
    EmailData__sv_BCC = v
    Return v
    Return 0
End Function
Global EmailData__sv_SUBJECT% = 0
Function EmailData__sget_SUBJECT%()
    EmailData__clinit()
    Return EmailData__sv_SUBJECT
    Return 0
End Function
Function EmailData__sset_SUBJECT%(v%)
    EmailData__clinit()
    EmailData__sv_SUBJECT = v
    Return v
    Return 0
End Function
Global EmailData__sv_CONTENT% = 0
Function EmailData__sget_CONTENT%()
    EmailData__clinit()
    Return EmailData__sv_CONTENT
    Return 0
End Function
Function EmailData__sset_CONTENT%(v%)
    EmailData__clinit()
    EmailData__sv_CONTENT = v
    Return v
    Return 0
End Function
Function EmailData__clinit%()
    If (EmailData__sinit <> 0) Then
        Return 0
    EndIf
    EmailData__sinit = 1
    Object__clinit()
    EmailData__sv_SERVER = jr_str(jls_0344ca57186d1644)
    EmailData__sv_NAME = jr_str(jls_9758ced11979e7a6)
    EmailData__sv_FROM = jr_str(jls_b8a42aefd148a1bd)
    EmailData__sv_TO = jr_str(jls_d1a7a14e1b71317c)
    EmailData__sv_CC = jr_str(jls_d1094f2d16d8dcef)
    EmailData__sv_BCC = jr_str(jls_e34e92996c4daa7e)
    EmailData__sv_SUBJECT = jr_str(jls_cd80c47f68cba8db)
    EmailData__sv_CONTENT = jr_str(jls_8ee27bcb300baec1)
    Return 0
    Return 0
End Function
Function EmailData__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailData__initFields(this)
    Return 0
    Return 0
End Function
Function EmailData__new_0%()
    Local this%
    EmailData__clinit()
    this = jnew(jcid_EmailData, jsize_EmailData)
    EmailData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0344ca57186d1644 "EMAIL_SERVER"
; jstr jls_8ee27bcb300baec1 "EMAIL_CONTENT"
; jstr jls_9758ced11979e7a6 "EMAIL_NAME"
; jstr jls_b8a42aefd148a1bd "EMAIL_FROM"
; jstr jls_cd80c47f68cba8db "EMAIL_SUBJECT"
; jstr jls_d1094f2d16d8dcef "EMAIL_CC"
; jstr jls_d1a7a14e1b71317c "EMAIL_TO"
; jstr jls_e34e92996c4daa7e "EMAIL_BCC"

