package model.entities;

import java.util.Collection;

import model.ai.AI;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 * Represent all the playable and enemy characters.
 *
 */
public abstract class AbstractCharacter extends MovableEntity {

    /**
     * 
     */
    private static final long serialVersionUID = 1371676753424457720L;
    private static final double MINDAMAGE = 1;
    private double life;
    private final double knockbackDelay;
    private final AI ai;
    private double limitKnockbackDelay;
    private double fireRate;
    private double bulletDamage;
    private double bulletRange;
    private final double bulletSteps;

    /**
     * 
     * @param h
     *            The HitboxCircle of this character.
     * @param ai
     *            The AI chosen for this character.
     * @param steps
     *            The number of steps performed during the movement. Represents
     *            the speed of this character.
     * @param collisionDamage
     *            The damage made by this character on collision with other
     *            entities.
     * @param life
     *            The health of this character.
     * @param knockBackDelay
     *            The time where the character is invulnerable, after that it is
     *            has been damaged.
     * @param fireRate
     *            The fire rate of this character
     * @param bulletDamage
     *            The damage made by bullets shot by this character.
     * @param bulletRange
     *            The range made by bullets shot by this character.
     * @param bulletSteps
     *            The speed of the bullets shot by this character.
     */
    public AbstractCharacter(final HitboxCircle h, final AI ai, final double steps, final double collisionDamage,
            final double life, final double knockBackDelay, final double fireRate, final double bulletDamage,
            final double bulletRange, final double bulletSteps) {
        super(h, steps, collisionDamage);
        this.life = life;
        this.knockbackDelay = knockBackDelay;
        this.ai = ai;
        this.fireRate = fireRate;
        this.bulletDamage = bulletDamage;
        this.bulletRange = bulletRange;
        this.bulletSteps = bulletSteps;
        this.limitKnockbackDelay = 0;
    }

    @Override
    protected Hitbox performMove(final double delta) {
        ai.decide((int) this.getLife());
        return ai.move(super.getHitbox(), super.getSteps(), delta);
    }

    /**
     * Create a bullet shoot by this character.
     * 
     * @param delta
     *            The delta of time.
     * @return A Collection of bullet shot
     */
    public Collection<Bullet> shoot(final double delta) {
        ai.decide((int) this.getLife());
        return ai.shoot(super.getHitbox(), delta, this.fireRate, this.bulletDamage, this.bulletRange, this.bulletSteps);
    }

    /**
     * Getter for the limit knockback delay.
     * 
     * @return The knockbackDelay
     */
    public double getLimitKnockbackDelay() {
        return limitKnockbackDelay;
    }

    /**
     * Decrement the value of the knockback delay by delta.
     * 
     * @param delta
     *            The delta of time.
     */
    protected void decrementKnockbackDelay(final double delta) {
        this.limitKnockbackDelay -= delta;
    }

    /**
     * Reset the knockback delay to its original value.
     */
    protected void resetKnockbackDelay() {
        this.limitKnockbackDelay = knockbackDelay;
    }

    /**
     * Subtract the damage, given as parameter, to the life.
     * 
     * @param dmg
     *            The damage taken.
     */
    public void takeDamage(final double dmg) {
        if (this.getLimitKnockbackDelay() <= 0 && this.life > 0) {
            this.life -= dmg;
            this.resetKnockbackDelay();
        }
    }

    /**
     * Modify a property of character based on the item provided.
     * 
     * @param item
     *            The item picked up.
     */
    public void pickUpItem(final Item item) {
        final Property p = item.getItemType().getProperty();

        switch (p) {
        case DAMAGE:
            this.bulletDamage += item.getValue();
            break;
        case FIRERATE:
            this.fireRate += item.getValue();
            break;
        case LIFE:
            this.life += item.getValue();
            break;
        case RANGE:
            this.bulletRange += item.getValue();
            break;
        default:
            break;

        }

        if (this.bulletDamage < MINDAMAGE) {
            this.bulletDamage = MINDAMAGE;
        }
    }

    /**
     * Get the value of the fireRate.
     * @return the fireRate.
     */
    public double getFireRate() {
        return fireRate;
    }

    /**
     * Get the health of this character.
     * 
     * @return the health.
     */
    public double getLife() {
        return life;
    }

    /**
     * Get the value of the knockback delay.
     * 
     * @return the knockback delay.
     */
    public double getKnockbackDelay() {
        return knockbackDelay;
    }
}
