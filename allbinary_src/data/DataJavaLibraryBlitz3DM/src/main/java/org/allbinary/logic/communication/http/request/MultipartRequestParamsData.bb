; jpackage org.allbinary.logic.communication.http.request
; jclass MultipartRequestParamsData extends Object
Global MultipartRequestParamsData__sinit% = 0
Global MultipartRequestParamsData__sv_HASHMAP% = 0
Function MultipartRequestParamsData__sget_HASHMAP%()
    MultipartRequestParamsData__clinit()
    Return MultipartRequestParamsData__sv_HASHMAP
    Return 0
End Function
Function MultipartRequestParamsData__sset_HASHMAP%(v%)
    MultipartRequestParamsData__clinit()
    MultipartRequestParamsData__sv_HASHMAP = v
    Return v
    Return 0
End Function
Function MultipartRequestParamsData__clinit%()
    If (MultipartRequestParamsData__sinit <> 0) Then
        Return 0
    EndIf
    MultipartRequestParamsData__sinit = 1
    Object__clinit()
    MultipartRequestParamsData__sv_HASHMAP = jr_str(jls_1cf5607c956c0807)
    Return 0
    Return 0
End Function
Function MultipartRequestParamsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipartRequestParamsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipartRequestParamsData__initFields(this)
    Return 0
    Return 0
End Function
Function MultipartRequestParamsData__new_0%()
    Local this%
    MultipartRequestParamsData__clinit()
    this = jnew(jcid_MultipartRequestParamsData, jsize_MultipartRequestParamsData)
    MultipartRequestParamsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1cf5607c956c0807 "MULTIPART_REQUEST_HASHMAP"

