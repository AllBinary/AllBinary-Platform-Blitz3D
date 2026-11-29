; jpackage org.allbinary.data.tables.user
; jinterface UserEntityInterface extends BasicDataTableInterface
; jabstract UserEntityInterface getAdministrators_0
; jabstract UserEntityInterface getStoreManagers_1
; jabstract UserEntityInterface getCustomers_0
; jabstract UserEntityInterface getUsersWithRole_1
; jabstract UserEntityInterface getUsers_1
; jabstract UserEntityInterface getUser_1
; jabstract UserEntityInterface login_2
; jabstract UserEntityInterface deleteWhere_2
; jabstract UserEntityInterface insert_1
; jabstract UserEntityInterface update_2
Global UserEntityInterface__sinit% = 0
Function UserEntityInterface__clinit%()
    If (UserEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    UserEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

