; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlData extends Object
Global AbSqlData__sinit% = 0
Global AbSqlData__sv_ANYSINGLECHARACTERMATCH% = 0
Function AbSqlData__sget_ANYSINGLECHARACTERMATCH%()
    AbSqlData__clinit()
    Return AbSqlData__sv_ANYSINGLECHARACTERMATCH
    Return 0
End Function
Function AbSqlData__sset_ANYSINGLECHARACTERMATCH%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_ANYSINGLECHARACTERMATCH = v
    Return v
    Return 0
End Function
Global AbSqlData__sv_ANYMULTICHARACTERMATCH% = 0
Function AbSqlData__sget_ANYMULTICHARACTERMATCH%()
    AbSqlData__clinit()
    Return AbSqlData__sv_ANYMULTICHARACTERMATCH
    Return 0
End Function
Function AbSqlData__sset_ANYMULTICHARACTERMATCH%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_ANYMULTICHARACTERMATCH = v
    Return v
    Return 0
End Function
Global AbSqlData__sv_MAXNUM% = 0
Function AbSqlData__sget_MAXNUM%()
    AbSqlData__clinit()
    Return AbSqlData__sv_MAXNUM
    Return 0
End Function
Function AbSqlData__sset_MAXNUM%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_MAXNUM = v
    Return v
    Return 0
End Function
Global AbSqlData__sv_MINSTRING% = 0
Function AbSqlData__sget_MINSTRING%()
    AbSqlData__clinit()
    Return AbSqlData__sv_MINSTRING
    Return 0
End Function
Function AbSqlData__sset_MINSTRING%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_MINSTRING = v
    Return v
    Return 0
End Function
Global AbSqlData__sv_MAXSTRING% = 0
Function AbSqlData__sget_MAXSTRING%()
    AbSqlData__clinit()
    Return AbSqlData__sv_MAXSTRING
    Return 0
End Function
Function AbSqlData__sset_MAXSTRING%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_MAXSTRING = v
    Return v
    Return 0
End Function
Global AbSqlData__sv_MAXBLOB% = 0
Function AbSqlData__sget_MAXBLOB%()
    AbSqlData__clinit()
    Return AbSqlData__sv_MAXBLOB
    Return 0
End Function
Function AbSqlData__sset_MAXBLOB%(v%)
    AbSqlData__clinit()
    AbSqlData__sv_MAXBLOB = v
    Return v
    Return 0
End Function
Function AbSqlData__clinit%()
    If (AbSqlData__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlData__sinit = 1
    Object__clinit()
    AbSqlData__sv_ANYSINGLECHARACTERMATCH = jr_str(jls_b14a7b8059d9c055)
    AbSqlData__sv_ANYMULTICHARACTERMATCH = jr_str(jls_0bcef9c45bd8a48e)
    AbSqlData__sv_MAXNUM = 19
    AbSqlData__sv_MINSTRING = 1
    AbSqlData__sv_MAXSTRING = 255
    AbSqlData__sv_MAXBLOB = 32000
    Return 0
    Return 0
End Function
Function AbSqlData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbSqlData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlData__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlData__new_0%()
    Local this%
    AbSqlData__clinit()
    this = jnew(jcid_AbSqlData, jsize_AbSqlData)
    AbSqlData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0bcef9c45bd8a48e "%"
; jstr jls_b14a7b8059d9c055 "_"

