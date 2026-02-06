package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.personaluserupd;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.general.menuindicator.menuindicator.MenuIndicatorBO;

/**
 * <p>[概 要] 個人ユーザ更新処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @see AbstractPublishingBC
 */
public final class PersonalUserUpdBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PersonalUserUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "PERSONAL_USER_UPD_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PersonalUserUpdBC.class);

    /**
     * ヒント句です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public PersonalUserUpdBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 電文返信用BOの作成
            MenuIndicatorBO resMessage = new MenuIndicatorBO();
            resMessage = (MenuIndicatorBO)req;

            if (MHH.isDebug()) {
                MHH.debug("PERSONAL_USER_UPD_BC 個人ユーザ更新処理:");
            }

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            // 個人ユーザ更新処理
            InsertClause insClause = new InsertClause();
            HintClause hintClause = new HintClause();
            WhereClause whereClause = new WhereClause();

            //初期化
            insClause.clear();
            hintClause.clear();
            whereClause.clear();
            hintClause.setComment(hintComment);

            // 条件を設定
            whereClause.stringColumn("A_TERM_ID").equal(resMessage.getTermId());
            // 個人ユーザEnからの削除
            SimpleSQLExecuter.delete(conn, "E_KOJIN_USER", whereClause, hintClause);
            // 個人ユーザEnへ登録
            // 個人ユーザ管理ＩＤ
            insClause.longColumn("A_KOJIN_USER_KAN_ID")
            .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KOJIN_USER_KAN_ID_SEQ"));
            // 端末管理ＩＤ
            insClause.stringColumn("A_TERM_ID").setValue(resMessage.getTermId());
            // 個人ユーザＩＤ
            insClause.stringColumn("A_KOJIN_USER_ID").setValue(resMessage.getPersonalUserId());
            // 個人ユーザ名称
            insClause.stringColumn("A_KOJIN_USER_NM").setValue(resMessage.getPersonalUserName());
            // 個人ユーザ読み仮名
            insClause.stringColumn("A_KOJIN_USER_KM").setValue(resMessage.getPersonalUserKm());
            // ユーザ所属会社名称
            insClause.stringColumn("A_USER_COMP_NM").setValue(resMessage.getCompanyNm());
            // ユーザ所属部署名称
            insClause.stringColumn("A_USER_BUMN_NM").setValue(resMessage.getBusyoNm());
            // 更新日時
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            // 更新者
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(resMessage.getUserId());
            //INSERT
            SimpleSQLExecuter.insert(conn, "E_KOJIN_USER", insClause, hintClause);

            // 個人ユーザ更新情報をコンテキストにPUT
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: PersonalUserUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */