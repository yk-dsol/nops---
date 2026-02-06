package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.base.services.rmi.severe.ISevereDestructionManagerRMI;
import jp.co.ntt_f.ops.base.services.rmi.severe.ResChangeBO;
import jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess.ServerAccess;
import jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess.GekijinConstants;

import java.util.HashMap;

import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 * <p>[概 要] 対向サイトの簡易しきい値定間隔計測開始処理呼び出しを実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public class SwitchOprationServerAccess extends ServerAccess {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchOprationServerAccess.java,v 1.4 2017/08/23 00:14:32 y-tuchiya Exp $";

    /**
     * <p>[概 要] スーパークラスコール後、サーバタイプを業務サーバに設定します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param svDataMap サーバデータマップ
     * @param gekijinJoutaiFlg 激甚状態フラグ
     * @param functionType 呼び出し元機能
     */
    public SwitchOprationServerAccess(HashMap svDataMap, int gekijinJoutaiFlg, int functionType) {
        super(svDataMap, gekijinJoutaiFlg, functionType);
        serverType = GekijinConstants.SERVER_TYPE_OPERATION;
    }
    
    /**
     * <p>[概 要] 業務サーバ処理をコールします。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public void run() {
        
        InitialContext ic = null;

        try {
            // リモートオブジェクト参照
            ic = getInitialContext("t3://" + getServerHostName() + ":" + getServerPort());

            // スタブを取得します
            ISevereDestructionManagerRMI obj = (ISevereDestructionManagerRMI) ic.lookup(getServerObject());

            // 簡易しきい値定間隔計測開始処理呼び出し
            ResChangeBO resChangeBO = obj.change(this.reqChangeBO);

            // 処理判定
            if (resChangeBO.getStatus().equals(SERVER_STATUS_OK)) {
                setStatus(SERVER_CALL_OK);
            } else {
                setStatus(SERVER_CALL_NG);
            }

        } catch (Exception e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00027", new String[] {getServerHostName(), getServerPort()}, e);
            setStatus(SERVER_CALL_NG);
        } finally {
            try {
                
                if (ic != null) {
                    ic.close();
                }
            } catch (NamingException e) {
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00027", new String[] {getServerHostName(), getServerPort()}, e);
            }
        }
    }
}
