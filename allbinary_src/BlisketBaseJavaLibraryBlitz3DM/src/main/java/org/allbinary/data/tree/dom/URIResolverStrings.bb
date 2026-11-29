; jpackage org.allbinary.data.tree.dom
; jclass URIResolverStrings extends Object
; jfield URIResolverStrings IMPORT_URL ATTEMPT BASE NEW_PATH NOTE URL_GLOBAL REQUIRED_EXTENSION RESOLVE
Global URIResolverStrings__sinit% = 0
Global URIResolverStrings__sv_instance% = 0
Function URIResolverStrings__sget_instance%()
    URIResolverStrings__clinit()
    Return URIResolverStrings__sv_instance
    Return 0
End Function
Function URIResolverStrings__sset_instance%(v%)
    URIResolverStrings__clinit()
    URIResolverStrings__sv_instance = v
    Return v
    Return 0
End Function
Function URIResolverStrings__clinit%()
    If (URIResolverStrings__sinit <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__sinit = 1
    Object__clinit()
    URIResolverStrings__sv_instance = URIResolverStrings__new_0()
    Return 0
    Return 0
End Function
Function URIResolverStrings__initFields%(this%)
    URIResolverStrings__uset_IMPORT_URL(this, jr_str(jls_d8c6729fcd3cccb5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_ATTEMPT(this, jr_str(jls_0985e664086ac357))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_BASE(this, jr_str(jls_54858f927b9dcaf0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_NEW_PATH(this, jr_str(jls_8cae6800f690f357))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_NOTE(this, jr_str(jls_cc74d6d86a34dfa0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_URL_GLOBAL(this, jr_str(jls_7c04f35784bd981c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_REQUIRED_EXTENSION(this, jr_str(jls_15a1941b53c11f2f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URIResolverStrings__uset_RESOLVE(this, jr_str(jls_785e254f4f43227d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function URIResolverStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return URIResolverStrings__initFields(this)
    Return 0
End Function
Function URIResolverStrings__new_0%()
    Local this%
    URIResolverStrings__clinit()
    this = jnew(jcid_URIResolverStrings, jsize_URIResolverStrings)
    URIResolverStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function URIResolverStrings__s_getInstance_0%()
    URIResolverStrings__clinit()
    Return URIResolverStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0985e664086ac357 "attempt to use xsl:import: href="
; jstr jls_15a1941b53c11f2f "~000ARequired Extension: "
; jstr jls_54858f927b9dcaf0 "~000ABase= "
; jstr jls_785e254f4f43227d "resolve"
; jstr jls_7c04f35784bd981c " is a urlglobal"
; jstr jls_8cae6800f690f357 "~000ANew path= "
; jstr jls_cc74d6d86a34dfa0 "~000ANote: "
; jstr jls_d8c6729fcd3cccb5 "/{import url}"

