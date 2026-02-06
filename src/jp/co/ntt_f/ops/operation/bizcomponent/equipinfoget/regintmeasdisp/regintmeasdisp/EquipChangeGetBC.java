package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipChangeBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipChangeRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備変更有無取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0075SP 対応により追加。
 *            2006/08/10 CWK2-0096MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/08/10 伊藤 正顕 CWK2-0096 MA 故障対応
 */
public class EquipChangeGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChangeGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChangeGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備変更有無取得処理ビジネスコンポネント";

    /**
     * 設備変更有無取得処理実行要求パラメータのバインドキーです。
     * <code>EquipChangeGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "EquipChangeGetReqBC";

    /**
     * 設備変更有無取得処理実行応答パラメータのバインドキーです。
     * <code>EquipChangeGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "EquipChangeGetResBC";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public EquipChangeGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 設備変更有無取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 設備変更有無取得要求パラメータ
            IEquipChangeBO requestBO = (IEquipChangeBO)context.get(REQUEST_BO_KEY);

            // 設備変更有無取得応答パラメータ
            IEquipChangeRsltBO responseBO = (IEquipChangeRsltBO)context.get(RESPONSE_BO_KEY);

            // データ作成日時取得
            DataCreateDateGetDAO dataCreateDateGetDAO = new DataCreateDateGetDAO(requestBO.getUserId());
            List dataCreateList = (List) dataCreateDateGetDAO.select(conn, requestBO);

            // レコード更新日時取得
            RecordUpdateDateGetDAO recordUpdateDateGetDAO = new RecordUpdateDateGetDAO(requestBO.getUserId());
            List recordUpdateList = (List) recordUpdateDateGetDAO.select(conn, requestBO);

            // ユニット取得日時取得
            UnitGetDateGetDAO unitGetDateGetDAO = new UnitGetDateGetDAO(requestBO.getUserId());
            List unitGetList = (List) unitGetDateGetDAO.select(conn, requestBO);

            // データ作成日時、レコード更新日時、ユニット取得日時、設備変更有無フラグを設定
            this.setResponseBO(requestBO, responseBO, dataCreateList, recordUpdateList, unitGetList);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 設備変更有無取得応答パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestBO 設備変更有無取得要求パラメータ
     * @param responseBO 設備変更有無取得応答パラメータ
     * @param dataCreateList データ作成日時
     * @param recordUpdateList レコード更新日時
     * @param unitGetList ユニット取得日時
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setResponseBO(IEquipChangeBO requestBO, IEquipChangeRsltBO responseBO, List dataCreateList,
            List recordUpdateList, List unitGetList) throws SQLException {

        boolean firstReqFlg = requestBO.isFirstReqFlg();

        Timestamp beforeDataCreateDate = requestBO.getDataCreateDate();
        Timestamp beforeRecordUpdateDate = requestBO.getRecordUpdateDate();
        Timestamp beforeUnitGetDate = requestBO.getUnitGetDate();

        Timestamp dataCreateDate = null;
        //CWK2-0096MA 修正開始
        //if (dataCreateList.get(0) != null) {
        if (dataCreateList.size() > 0) {
        //CWK2-0096MA 修正終了
            dataCreateDate = (Timestamp)dataCreateList.get(0);
        }
        Timestamp recordUpdateDate = null;
        //CWK2-0096MA 修正開始
        //if (recordUpdateList.get(0) != null) {
        if (recordUpdateList.size() > 0) {
        //CWK2-0096MA 修正終了
            recordUpdateDate = (Timestamp)recordUpdateList.get(0);
        }
        Timestamp unitGetDate = null;
        //CWK2-0096MA 修正開始
        //if (unitGetList.get(0) != null) {
        if (unitGetList.size() > 0) {
        //CWK2-0096MA 修正終了
            unitGetDate = (Timestamp)unitGetList.get(0);
        }

        if (MHH.isDebug()) {
            MHH.debug("前回データ作成日時：" + beforeDataCreateDate);
            MHH.debug("今回データ作成日時：" + dataCreateDate);
            MHH.debug("前回レコード更新日時：" + beforeRecordUpdateDate);
            MHH.debug("今回レコード更新日時：" + recordUpdateDate);
            MHH.debug("前回ユニット取得日時：" + beforeUnitGetDate);
            MHH.debug("今回ユニット取得日時：" + unitGetDate);
        }

        boolean equipChangeFlg = false;

        if (firstReqFlg) {
            // 初回要求の場合
            equipChangeFlg = true;
        } else {
            // 初回要求以外の場合
            if ((beforeDataCreateDate != null && dataCreateDate != null)
                    && (dataCreateDate.compareTo(beforeDataCreateDate) > 0)) {
                // 前回データ作成日時 ≠ 今回データ作成日時 の場合
                equipChangeFlg = true;

            } else if ((beforeDataCreateDate == null && dataCreateDate != null)
                    || (beforeDataCreateDate != null && dataCreateDate == null)) {
                // 前回データ作成日時、今回データ作成日時 どちらか一方が未設定の場合
                equipChangeFlg = true;
            } else {
                if ((beforeRecordUpdateDate != null && recordUpdateDate != null)
                        && (recordUpdateDate.compareTo(beforeRecordUpdateDate) > 0)) {
                    // 前回レコード更新日時 ≠ 今回レコード更新日時 の場合
                    equipChangeFlg = true;

                } else if ((beforeRecordUpdateDate == null && recordUpdateDate != null)
                        || (beforeRecordUpdateDate != null && recordUpdateDate == null)) {
                    // 前回レコード更新日時、今回レコード更新日時 どちらか一方が未設定の場合
                    equipChangeFlg = true;
                } else {

                    if ((beforeUnitGetDate != null && unitGetDate != null)
                            && (unitGetDate.compareTo(beforeUnitGetDate) > 0)) {
                        // 前回ユニット取得日時 ≠ 今回ユニット取得日時 の場合
                        equipChangeFlg = true;

                    } else if ((beforeUnitGetDate == null && unitGetDate != null)
                            || (beforeUnitGetDate != null && unitGetDate == null)) {
                        // 前回ユニット取得日時、今回ユニット取得日時 どちらか一方が未設定の場合
                        equipChangeFlg = true;
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("設備変更有無フラグ：" + equipChangeFlg);
        }

        responseBO.setEquipChangeFlg(equipChangeFlg);
        responseBO.setDataCreateDate(dataCreateDate);
        responseBO.setRecordUpdateDate(recordUpdateDate);
        responseBO.setUnitGetDate(unitGetDate);

        if (MHH.isDebug()) {
            MHH.debug("設備変更有無取得応答パラメータ：" + responseBO.toString());
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: EquipChangeGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */